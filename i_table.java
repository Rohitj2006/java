
import java.util.Scanner;

public class i_table {
    public static int printTable(int a){
     for(int i = 1 ; i<=10 ; i++ ){
        int table = a*i;
        return a*i;
        }        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        printTable(a)
    }
}
