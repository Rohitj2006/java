import java.util.*;
public class J_exercise_b {
    public static void Odd_sum(int n){
        int sum = 0;
        for(int i = 1 ; i <= n ; i+= 2){
            sum += i ;
        }   
        System.out.println(sum);
    return;
 } public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    Odd_sum(n);

 }
}
