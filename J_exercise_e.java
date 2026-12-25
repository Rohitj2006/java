import java.util.Scanner;

public class J_exercise_e {
    public static void Age(int a) {
        if(a>18){
            System.out.println("Eligible");
        }else if (a>= 0){
            System.out.println("Invalid age");
        }else{
            System.out.println("NOT Eligible");
         }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        Age(a);
    }
}
