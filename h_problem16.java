//  hollow butterfly
import java.util.Scanner;

public class h_problem16 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
            //  UPPER HALF
        for(int i = 1 ; i<= n ;i++ ){
            // LEFT WING
         for(int j = 1 ; j<=i ; j++){
            if(i==j || j==1 ){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
         }     // MIDDLE SPACE
         for(int j = 1 ; j<=(2*(n-i)); j++){
            System.out.print("  ");
         }     // RIGHT WING
         for(int j = 1 ; j<=i ; j++){
            if(i==j|| j ==1 ){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
         } System.out.println();
        } //  LOWER HALF
        for(int i = n ; i>= 1 ;i-- ){
            // LEFT WING
         for(int j = 1 ; j<=i ; j++){
            if(i==j || j==1 ){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
         }     // MIDDLE SPACE
         for(int j = 1 ; j<=(2*(n-i)); j++){
            System.out.print("  ");
         }     // RIGHT WING
         for(int j = 1 ; j<=i ; j++){
            if(i==j|| j ==1 ){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
         } System.out.println();
        }
    }
}
