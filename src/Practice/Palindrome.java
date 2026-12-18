package Practice; // package name for this file
import java.util.Scanner; // importing Scanner to take input from user
public class Palindrome { // main class declaration
    public static void main (String [] Raj ){ // main method starts here
       Scanner SC = new Scanner (System.in) ; // creating scanner object for keyboard input
       System.out.println("enter the number to check the number is palindrome or not "); // asking user for a number
       int number = SC.nextInt(); // reading integer value from user
       int ori = number ; // saving original number becuase number will change in loop
       int reverse = 0 ; // varible to store the reversed number
       while (number > 0 ){ // loop runs till number becomes 0
           int rem = number % 10 ; // getting last digit using remainder
           reverse = reverse * 10 + rem ; // adding digit to reverse in right place
           number = number / 10; // removing last digit from number

       }
       System.out.println("original number :" + number); // prints number which is now 0 after loop
       System.out.println("Reversed number :" + reverse); // prints the reversed number

       if (ori  == reverse ) { // checking if original and reversed are same
           System.out.println(ori + " : is a palindrome number"); // printed if both match
       }else{ // if they do not match
           System.out.println(ori +" : is not a palindrome number"); // printed when not palindrome
       }
    }
}

/*
 * This program checks if a user entered number is a palindrome or not.
 * It uses a while loop with modulo and division to reverse the digits one by one.
 * We save the original number in ori before the loop changes number to zero.
 * Then an if-else check compares ori and reverse to print the final ans.
 */
