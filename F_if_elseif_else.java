import java.util.Scanner;
public class F_if_elseif_else {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age >= 18){
            System.out.println("Adult");
        } else if (age <=0){
            System.out.println("Invalid age");
        }else{
            System.out.println("Not an Adult");
        }
    }
}


