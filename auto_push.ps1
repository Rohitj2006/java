param([switch]$Loop)

$ErrorActionPreference = "Continue"
$env:GIT_TERMINAL_PROMPT = "0"
$env:GCM_INTERACTIVE = "never"

$scriptRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$gitCmd = (Get-Command git.exe -ErrorAction SilentlyContinue).Source
if (-not $gitCmd) {
    $gitCmd = "C:\Program Files\Git\cmd\git.exe"
}
if (-not (Test-Path -LiteralPath $gitCmd)) {
    throw "git.exe not found."
}

$repo = (& $gitCmd -C $scriptRoot rev-parse --show-toplevel).Trim()
if ($LASTEXITCODE -ne 0 -or [string]::IsNullOrWhiteSpace($repo)) {
    throw "This folder is not a Git repository."
}

Set-Location -LiteralPath $repo
$gitDir = (& $gitCmd rev-parse --git-dir).Trim()
$logFile = Join-Path $gitDir "auto-save.log"
$indexLock = Join-Path $gitDir "index.lock"

function Write-Log {
    param([string]$Message)
    try {
        if ((Test-Path -LiteralPath $logFile) -and (Get-Item -LiteralPath $logFile).Length -gt 262144) {
            $tail = Get-Content -LiteralPath $logFile -Tail 200
            Set-Content -LiteralPath $logFile -Value $tail
        }
        $timestamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
        Add-Content -LiteralPath $logFile -Value "[$timestamp] $Message"
    }
    catch {
        # Ignore logging errors to stay completely silent.
    }
}

while ($true) {
    try {
        if (Test-Path -LiteralPath $indexLock) {
            Write-Log "SKIP: index.lock exists."
        }
        else {
            & $gitCmd add --all
            if ($LASTEXITCODE -ne 0) {
                throw "git add failed."
            }

            & $gitCmd diff --cached --quiet
            $hasStaged = ($LASTEXITCODE -eq 1)

            if ($hasStaged) {
                $stamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
                & $gitCmd commit -q -m "Auto-save $stamp"
                if ($LASTEXITCODE -ne 0) {
                    throw "git commit failed."
                }
                Write-Log "Committed local changes."
            }

            $branch = (& $gitCmd rev-parse --abbrev-ref HEAD).Trim()
            if ($LASTEXITCODE -ne 0 -or [string]::IsNullOrWhiteSpace($branch) -or $branch -eq "HEAD") {
                $branch = "main"
            }

            & $gitCmd fetch -q origin $branch
            if ($LASTEXITCODE -ne 0) {
                throw "git fetch failed (offline or remote error)."
            }

            $hasRemoteBranch = $false
            & $gitCmd rev-parse --verify "refs/remotes/origin/$branch" *> $null
            if ($LASTEXITCODE -eq 0) {
                $hasRemoteBranch = $true
            }

            if ($hasRemoteBranch) {
                $behind = [int]((& $gitCmd rev-list --count "HEAD..origin/$branch").Trim())
                if ($behind -gt 0) {
                    & $gitCmd pull -q --rebase origin $branch
                    if ($LASTEXITCODE -ne 0) {
                        & $gitCmd rebase --abort *> $null
                        throw "git pull --rebase failed (reverted)."
                    }
                    Write-Log "Pulled $behind remote commit(s)."
                }

                $ahead = [int]((& $gitCmd rev-list --count "origin/$branch..HEAD").Trim())
                if ($ahead -gt 0) {
                    & $gitCmd push -q -u origin $branch
                    if ($LASTEXITCODE -ne 0) {
                        throw "git push failed."
                    }
                    Write-Log "Pushed $ahead commit(s) to origin/$branch."
                }
            }
            else {
                & $gitCmd push -q -u origin $branch
                if ($LASTEXITCODE -ne 0) {
                    throw "git push failed (initial)."
                }
                Write-Log "Initial push to origin/$branch completed."
            }
        }
    }
    catch {
        Write-Log "ERROR: $($_.Exception.Message)"
        if (-not $Loop) {
            break
        }
    }

    if (-not $Loop) {
        break
    }

    Start-Sleep -Seconds 60
}
