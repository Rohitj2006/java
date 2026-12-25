import java.util.Scanner;

public class i_fact_function {
    public static int calculateFact( int a){
        if(a<0){
            return ;
        }
            return (a*calculateFact(a-1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println(calculateFact(a));
    }
}
