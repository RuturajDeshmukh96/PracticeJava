package FACTORIAL; // package name
import java.util.Scanner; // importing Scanner class to take user input
public class FACT1 { // class for finding factorial from user input

    public static void main(String [] raje ){ // main method starts here

        Scanner Scan = new Scanner (System.in); // creating Scanner objct to read keyboard input
        System.out.println("Enter the number here which factorial you want :  "); // asking user to type a number
        int number  = Scan.nextInt(); // reading integer typed by user
        int fact = 1 ; // variable to store factorial result, starting at 1

        for (int i = 1 ; i <= number ; i++){ // loop runs from 1 till number
            fact = fact * i ; // multiplying fact by i in each step
        }
        System.out .println(number +""+"'  s factorial is the "+ fact); // printing the calulated factorial

    }
}

/*
 * Study Note Summary:
 * This programe takes a number from the user with Scanner and finds its factorial.
 * A for loop multiplies numbers from 1 up to the entered number into fact.
 * Finally, it prints the number and its factorial value on the screen.
 */
