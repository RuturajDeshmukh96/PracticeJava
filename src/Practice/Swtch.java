package Practice; // Practice package
import java .util.*; // importing java.util for Scanner
public class Swtch { // class Swtch
    static void main() { // static main method without args
        System.out.println("Enter the number for testing "); // asking user to type a number
        Scanner sc  =  new Scanner(System.in); // creating Scanner object for input
        int but = sc .nextInt(); // reading integer choice into but variable
        switch (but){ // switch statment checks value of but
            case 1 : // runs when but is 1
                System.out.println("one "); // prints one
                break; // break stops falling into next case
            case 2 : // runs when but is 2
                System.out.println("two"); // prints two
                break; // exits switch block
            case 3 : // runs when but is 3
                System.out.println("three"); // prints three
                break; // exits switch block
            default: // defult case runs if none of 1, 2, or 3 matched
                System.out.println("enter the valid no : "); // prints message for invalid input
        }
    }
}

/*
 * This file practices the switch-case statement in Java.
 * It reads an integer from the user using Scanner and checks it against cases 1, 2, and 3.
 * Each case prints its word and uses break so the next cases do not run too.
 * If the user enters anything else, the default block prints a reminder message.
 */
