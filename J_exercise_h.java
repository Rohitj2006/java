
import java.util.Scanner;

public class J_exercise_h {
    public static void XpowerY(int x, int n ) {
        System.out.println(Math.pow(x, n));
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();

        XpowerY(x, n);
    }
}
