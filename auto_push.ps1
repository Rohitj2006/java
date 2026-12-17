param([switch]$Loop)

$ErrorActionPreference = "Stop"

$scriptRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$repo = git -C $scriptRoot rev-parse --show-toplevel
if ($LASTEXITCODE -ne 0) {
    throw "This folder is not a Git repository."
}

Set-Location $repo
$gitDir = git rev-parse --git-dir
$logFile = Join-Path $gitDir "auto-save.log"

function Write-Log {
    param([string]$Message)
    $timestamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
    Add-Content -LiteralPath $logFile -Value "[$timestamp] $Message"
}

Write-Output "AUTO_SAVE_STARTED"

while ($true) {
    try {
        git add --all
        if ($LASTEXITCODE -ne 0) {
            throw "git add failed."
        }

        git diff --cached --quiet
        if ($LASTEXITCODE -eq 1) {
            $stamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
            git commit -m "Auto-save $stamp"
            if ($LASTEXITCODE -ne 0) {
                throw "git commit failed."
            }
        }
    }
    catch {
        Write-Log "ERROR: $($_.Exception.Message)"
        if (-not $Loop) {
            throw
        }
    }

    try {
        git fetch origin
        if ($LASTEXITCODE -ne 0) {
            throw "git fetch failed."
        }

        git rev-parse --verify refs/remotes/origin/main *> $null
        if ($LASTEXITCODE -eq 0) {
            git pull --rebase origin main
            if ($LASTEXITCODE -ne 0) {
                throw "git pull --rebase failed."
            }
        }

        git push -u origin main
        if ($LASTEXITCODE -ne 0) {
            throw "git push failed."
        }

        Write-Log "GitHub sync completed."
    }
    catch {
        Write-Log "OFFLINE_OR_SYNC_ERROR: $($_.Exception.Message)"
    }

    if (-not $Loop) {
        break
    }

    Write-Output "AUTO_SAVE_READY"
    Start-Sleep -Seconds 60
}
