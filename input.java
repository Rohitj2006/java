import java.util.Scanner;

public class input {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
     int a = sc.nextInt(); // for one int char or floting no
     System.out.println("The number is " + a);
                   //or
        String n = sc.nextLine(); // for whole sentence 
        System.out.println(n);
    }
}
