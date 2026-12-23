
import java.util.Scanner;

public class h0_quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int sum = 0;
        // for(int i = 1 ; i<5; i++){
        //    sum = sum+i;
        // }
        // System.out.println(sum);

                // Table 
        int n = sc.nextInt();
        
        for(int i = 1 ; i<= 10 ; i++){
            System.out.println(n+" X "+i+ " = "+(n*i));
        }
    }
}
