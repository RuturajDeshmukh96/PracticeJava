package Scenario_Based; // package name
import java.util.*; // importing Scanner and utility classes
public class Scex { // public class Scex

    public static void main(String[] args) { // main method starts here

        System.out.println("Enter your bill Amount : "); // asking user to type bill amount

        Scanner scan = new Scanner(System.in); // making Scanner object for keyboard input

        int BillAmount = scan.nextInt(); // reading integer bill amount from user

        if (BillAmount >= 2000) { // checking if bill is 2000 or more
            System.out.println("Congratulations..! You get 10% discount on your bill"); // prints discount message if true
        } else { // runs when bill is less than 2000
            System.out.println("Thank you for shopping... Visit again"); // prints thank you message

        }
    }
}

/*
 * Summary: This program checks if a customer gets a discount using if-else.
 * It takes the bill amount from the user through Scanner input.
 * If the amount is 2000 or above, it prints a 10% discount mesage,
 * otherwise it prints a simple thank you statment.
 */
