import java.util.Scanner;

public class D_input_in {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine(); // for full line
        // next() = for string but for single word 
        // nextInt() for integer type
        // nextLong() for long integer type
        // next()charAt(0) for char type
        // nextfloat() for floating type

        System.out.println("Good Morning , " + a);
    }
}
