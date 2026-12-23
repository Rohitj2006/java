
import java.util.Scanner;

public class h_problem14 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Outer loop 
        for(int i = 1; i <=n ; i++){
            // Inner loop 

            for(int j = 1; j<= i ; j++){
                System.out.print("*");
            }for(int j = 1; j<= (2*(n-i)); j++){
                System.out.print(" ");
            }for(int j = 1 ; j<= i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }for(int i = n ; i>= 1 ; i--){
            for(int j = 1 ; j<= i ; j++){
                System.out.print("*");
            }
            for(int j = 1 ; j<= (2*(n-i)) ; j++){
                System.out.print(" ");
            }
            
            for(int j = 1 ; j<= i ; j++){
                System.out.print("*");
            }System.out.println();
        }
    }
}
