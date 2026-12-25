
import java.util.Scanner;

public class i_mul_fun {
    public static int calculatemultiplication( int a , int b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        
        System.out.println("prpduct of two no is : "+calculatemultiplication(a, b)) ;
        }
}
