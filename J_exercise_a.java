import java.util.Scanner;

public class J_exercise_a {
    public static void FindAvg(int a ,int b, int c){
         System.out.println((a+b+c)/3);
         return ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        FindAvg(a, b, c);
    }
}
