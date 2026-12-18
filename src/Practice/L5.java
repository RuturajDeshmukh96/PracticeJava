package Practice; // package name
import java.util.Scanner; // importing Scanner to take user input
public class L5 { // class L5 starts here
    public static void main (String [] args ){ // main method starts

        Scanner sc = new Scanner(System .in); // creating Scanner object sc

        System.out.println(" Enter A element "); // asking user for first number
        int a = sc.nextInt(); // reading first number into varible a
        System.out.println("Enter B element"); // asking user for second number
        int b = sc.nextInt(); // reading second number into varible b
        System.out.println("Enter C element "); // asking user for third number
        int c = sc.nextInt() ; // reading third number into varible c

        System.out.println("A : " + a+ " "+"B : " + b + " " +"C : " + c ); // printing all three values


        // comparng a against b and c using && (AND)
        if (a >= b && a >= c){
            System.out.println("\nA is bigger "); // prints A is bigger
            //
        }else if (b >= a && b >= c ){ // checking if b is largest
            System.out.println("\nB is bigger "); // prints B is bigger
        }else if (c >= b && c >= a){ // checking if c is largest
            System.out.println("\nC is bigger"); // prints C is bigger
        }else { // fallback case
            System.out.println("Insert the element "); // fallback message
        }
        sc.close(); // closing the scanner after use
    }
}
/*
 * This program finds the biggest number among three user inputs a, b, and c.
 * It reads three integers into varibles using Scanner and prints them out.
 * Then an if-else-if ladder checks each number by comparng it with the other two using &&.
 * Finally it prints which one is bigger and closes the Scanner.
 */
