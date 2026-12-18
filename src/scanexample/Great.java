package scanexample; // package name
import java . util.Scanner; // importing Scanner class

public class Great { // class to check if input is greater than 8

    public static void main (String [] args  ){ // main method runs first

        Scanner sc = new Scanner (System.in); // creating scanner for keyboard input

        System.out.println("Enter the value :"); // asking user to type a number
        int a = sc.nextInt(); // storing typed integer in varible a

        System.out.println("Entered the value is :") ; // prints message
        System.out.println (a >8); // checks if a is bigger than 8 and prints true or false

    }
}

/*
This simple programe checks whether a user's number is greater than 8.
It reads one integer using Scanner and saves it inside variable a.
Then the expression a > 8 returns a boolean true or false value directly.
Good practice for comparison operators and boolean results in Java.
*/

