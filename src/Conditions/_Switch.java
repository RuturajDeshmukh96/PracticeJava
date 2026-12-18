package Conditions; // package declaration
import java .util.Scanner; // importing Scanner for keyboard input
public class _Switch { // public class _Switch
    public static void main(String[] args) { // main method starts here
        System.out.println("Enter your age"); // asking user to enter age
        Scanner scan = new Scanner(System.in); // making Scanner objct to read input
        int age = scan.nextInt(); // storing entered integer in age varible

        switch(age){ // switch block checking exact age values

        case 18: // matches if user enters 18
        System.out.println("you are adult now"); // prints adult message
        break; // exits switch block

        case 25: // matches if user enters 25
        System.out.println("you are mature "); // prints mature message
        break; // exits switch block
        case 55: // matches if user enters 55
        System.out.println("you are senior now "); // prints senior message
        break; // exits switch block

            default: // runs when input does not match 18, 25, or 55
                System.out.println(" just enjoy the journy don't think about your age"); // prints default message


    }
    }
}

/*
 * Summary: This file shows how switch-case works with user input.
 * Scanner reads the user's age and passes it into the switch statement.
 * Matching cases print a message and use break to stop,
 * while default prints a fallback message for any other age.
 */