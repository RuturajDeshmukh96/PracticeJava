package FACTORIAL; // package folder name
import java.util.Scanner ; // importing Scanner for user input
public class FACT7 { // class that prints factorial step by step
    public static void main (String []args ){ // main method starts execution
        System.out.println("Enter your number here"); // asking user for a number
        Scanner Rut = new Scanner (System.in); // creating Scanner object named Rut
        int num = Rut.nextInt(); // storing user's number in num
        int fact = 1; // starting factorial variable with 1

        // loop runs from 1 till num and prints each step
        for (int i = 1 ; i <= num ;i++){

            fact = fact * i ; // multiplying fact by current i value

            System.out .println(fact); // printing current factorial at every step
        }// done


    }
}

/*
 * Study Note Summary:
 * This file reads a number from the user and computes factorial using a for loop.
 * Unlike the other files, the print statment is inside the loop here.
 * Becase of that, it prints the running multiplication values step by step until num.
 */
