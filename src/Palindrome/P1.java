package Palindrome; // package name for palindrome programs
import java.util.Scanner ; // importing Scanner to take user input
public class P1 { // class P1 starts
    public static void main (String [] raj ){ // main method to run the code
    Scanner scan = new Scanner (System.in); // creating scanner object to read from keyboard
    System.out.println(" Enter the number to  Check the number is  palindorme or not "); // asking user to type a number
    int number = scan.nextInt(); // reading integer input into number
    int original = number ; // saving original number before loop changes it
    int reverse = 0; // varible to build the reversed number

    while (number > 0 ){ // lopp runs till number becomes 0
        int rem = number % 10 ; // getting last digit using remainder
        reverse = reverse * 10 + rem ; // adding digit to reverse number

        number = number / 10 ; // removing last digit from number
    }
    System.out.println("printing original number" + original); // printing original number
    System.out.println("printing reverse number "+reverse); // printing reversed number
    if (reverse == original ) { // checking if reversed number equals original
        System.out.println("this is the palindrome number "); // true means palindrome
    }else{ // otherwise not a palindrome
        System.out.println("this is  not a palindrome number"); // printing not palindrome
    }
    }
}

/*
 * This program checks if a user-entered number is a palindrome or not.
 * Using a while loop, it takes each last digit with % 10 and builds the reverse.
 * We save a copy in original because the loop divides number down to zero.
 * At the end, comparing original and reverse tells us if both read the same.
 */
