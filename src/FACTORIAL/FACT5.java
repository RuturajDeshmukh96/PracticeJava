package FACTORIAL; // package declaration
import java.util.Scanner ; // importing Scanner to read input from user
public class FACT5 { // class for factorial calculation

    public static void main (String [] raje ){ // main method to start program

        Scanner sc = new Scanner (System.in); // creating Scanner object named sc
        System.out.println("enter the number which's factoial u want "); // prompt asking user for a number
        int number = sc.nextInt(); // reading integer value into number
        int fact = 1; // varible to hold factorial answer
        for (int i=1; i<=number ; i ++){ // loop runs from 1 up to number
            fact = fact*i; // multiplying fact with loop counter i

        }
        System.out.println("the factorial of given number is the : " + fact ); // printing final factorial output
    }
}

/*
 * Study Note Summary:
 * This file asks the user for a number using Scanner and calculates its factorial.
 * Inside the for loop, fact keeps getting multiplied by i from 1 to number.
 * Once the lopp finishes, it displays the factorial result.
 */
