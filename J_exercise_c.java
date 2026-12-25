
import java.util.Scanner;

public class J_exercise_c {
    public static int Findgreater(int a , int b){
        if(a>b){
            return(a);
        }else{
            return b;
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Greater no is "+Findgreater(a, b));

    }
}
