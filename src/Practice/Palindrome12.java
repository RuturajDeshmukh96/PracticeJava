package Practice; // package declaration
import java.util.Scanner ; // importing Scanner class for user input
public class Palindrome12 { // class named Palindrome12
    public static void main (String [] args ){ // starting point of program
Scanner Sc = new Scanner (System.in); // making scanner object to read input
System.out.println("enter the palindrome number"); // prompting user to enter number
        int number = Sc.nextInt(); // storing user number in number variable
        int reverse =  0 ; // starting reverse with 0
int ori = number ; // keeping a copy of original number
        while (number > 0 ){ // lopp runs until all digits are checked

            int rem = number%10; // taking out the last digit

            reverse = reverse * 10 + rem ; // shifting old digits left and adding new digit
            number = number / 10 ; // cutting off the last digit


            }
        if  (ori == reverse ) { // statment checks if original equals reversed
            System.out.println("this is palindrome number "); // prints when it is palindrome
        }else{ // runs when both numbers are different
            System.out.println("not a palindrome number"); // prints when not palindrome
        }

    }
}

/*
 * This file is another practice program to test palindrome numbers.
 * It reads an integer from the user with Scanner and reverses it inside a while loop.
 * Since number becomes 0 at the end, ori holds the starting value for comparison.
 * Finally if-else prints whether the input reads the same backwards and forwards.
 */
