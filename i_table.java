
import java.util.Scanner;

public class i_table {
    public static void printTable(int a){
     for(int i = 1 ; i<=10 ; i++ ){
        int table = a*i;
        return;
        }        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println(printTable(a));
    }
}
