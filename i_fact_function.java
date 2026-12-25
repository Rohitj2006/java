import java.util.Scanner;

public class i_fact_function {
    public static void  calculateFact( int a){
        if(a<0){
            return;
        }
            int fact = 1;
            for(int i = a ; i>=1 ; i--){
                fact = fact*i;
            }
            System.out.println(fact);
            
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println(calculateFact(a));
    }
}
