package Practice;
import java.util.Scanner;
public class L5 {
    public static void main (String [] args ){

        Scanner sc = new Scanner(System .in);

        System.out.println(" Enter A element ");
        int a = sc.nextInt();
        System.out.println("Enter B element");
        int b = sc.nextInt();
        System.out.println("Enter C element ");
        int c = sc.nextInt() ;

        System.out.println("A : " + a+ " "+"B : " + b + " " +"C : " + c );


        if (a >= b && a >= c){
            System.out.println("\nA is bigger ");
            //
        }else if (b >= a && b >= c ){
            System.out.println("\nB is bigger ");
        }else if (c >= b && c >= a){
            System.out.println("\nC is bigger");
        }else {
            System.out.println("Insert the element ");
        }
        sc.close();
    }
}
