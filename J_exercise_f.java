
import java.awt.SystemColor;
import java.util.Scanner;

public class J_exercise_f {
    public static void Infiniteloop(int a) {
        do{
            System.out.println(a+a);
        }while(true);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        Infiniteloop(a);
    }
}
