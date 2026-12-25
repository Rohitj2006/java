
import java.util.Scanner;

public class i_evenfun {
    public static void EvenorOdd(int a){
        if(a%2 == 0){
            System.out.println("Even");
            return;
        }else{
            System.out.println("Odd");
            return;
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        EvenorOdd(a);
    }
}
