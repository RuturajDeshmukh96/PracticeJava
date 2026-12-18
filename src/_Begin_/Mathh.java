package _Begin_; // package declaration

public class Mathh { // class to check even or odd numbr
public static void main (String [] args ) { // main method starts here
    int num = 15; // varible num holds the number to test

    if (num % 2 == 0) { // checking if remainder is 0 when divided by 2

        System.out.println("Even"); // prints Even if divisible by 2
    } else { // otherwise remainder is not 0
        System.out.println("Odd"); // prints Odd when number is not divisible by 2
    }

}

}

/*
 * Main concept: Checking even or odd using modulus (%) and if-else.
 * This program stores 15 in num and divides it by 2 to check
 * the remainder. Since 15 % 2 is not 0, the else part runs
 * and prints Odd on the screen.
 */
