package FACTORIAL; // package folder name
import java.util.Scanner; // bringing in Scanner for reading input
public class Fact3 { // class to calculate factorial

    public static void main(String[] args) { // main method where execution begins
        Scanner scan = new Scanner(System.in); // making Scanner object for keyboard input

        System.out.println("enter the number which you want to check for FACTORIAL :"); // telling user to enter a number

        int number = scan.nextInt(); // storing user input inside number variable

        int fact = 1 ; // starting factorial value with 1

        for (int i = 1; i <= number; i++) { // loop goes from 1 to number
            fact = fact * i; // updating fact by multiplying with i

        }
        System.out.println("the factorial " +  number + " IS"+ " " +  fact); // printng the final answer
    }
}

/*
 * Study Note Summary:
 * Here we find the factorial of any number given by the user using Scanner.
 * It uses a for loop to multiply all integers from 1 up to that number.
 * Then it prints out the final factorial statment in the console.
 */
