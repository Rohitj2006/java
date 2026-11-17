import java.util.Scanner;

public class conditional_st {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a >= 18) {
            System.out.println("YOU ARE  ELIGIBLE FOR VOTING");
        }
        else if(a <= 0) {
            System.out.println("YOU ARE ENTERING INVALID AGE ");
        }
        else {
            System.out.println("YOU ARE NOT ELIGIBLE FOR VOTING");
    }
}
}
