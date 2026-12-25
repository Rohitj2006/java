import java.util.Scanner;

public class J_exercise_d {
    public static double  calCircumference(int r){
        double c = 2*3.14*r;

        return c;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();

        System.out.println("Circumference of the circle is : "+ calCircumference(r));
    }
}
