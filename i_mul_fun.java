
import java.util.Scanner;

public class i_mul_fun {
    public static int calculatemultiplication( int a , int b){
        int mul = a*b;
        return mul;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int mul = calculatemultiplication(a, b);
        System.out.println(mul) ;
        }
}
