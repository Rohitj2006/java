import java.util.Scanner;

public class H_loop{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         
        // For loop
        for(int i = 0 ; i<5 ; i++){
            System.out.println("Hello world");
        }
        for(int i = 0 ; i<=10 ; i++){
            System.out.println(i);
        }
        //  While loop
        int i = 0;
        while(i<11){
            System.out.println(i);
            i++ ;
        }

        // Do while
        int j = 0; 
        do { 
            System.out.println(j);
            j++;
        } while (j<=10);
    }
}