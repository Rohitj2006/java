import java.util.Scanner;
public class G_switch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        // if( a == 1){
        //     System.out.println("Hello");
        // }else if( a == 2){
        //     System.out.println("Namaste");
        // }else if( a == 3){
        //     System.out.println("Bonjour");
        // }else{
        //     System.out.println("Invalid button");
        // }

        // This can be also wrriten as 
        switch(a){
            case 1: System.out.print("Hello");
            break;
            case 2 : System.out.print("Namaste");
            break;
            case 3 : System.out.print("Bonjour");
            break;
            default : System.out.print("Invalid button");
           }
         
    }
}
