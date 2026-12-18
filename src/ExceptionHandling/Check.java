package ExceptionHandling; // package name where this file is kept

import java.sql.SQLOutput; // unused import kept in file

public class Check { // making class named Check

    public static void main (String [] ags ) { // main method where programe starts running
        try { // try block to put risky code that can give error
            int a = 19 ; // varible a with value 19
            int b = 0 ; // varible b set to 0
            System.out.println(a/b); // dividing by 0 throws error so rest of try skips
            System.out.println(a); // this line will not run after error
            System.out.println(b); // this line also gets skipped
        } catch (Exception e ){ // catch block catches the error so program wont crash
            System.out.println("The code is not working of Divison : "); // printing error message for user
        }
        finally { // finally block runs no matter error happens or not
            System.out.println("This is Fianal block its always Run : "); // printing message from finally block
        }
    }
}

/*
 * This programe is about basic exception handling using try, catch, and finally blocks.
 * Inside try, dividing 19 by 0 causes an arithmetic error at runtime.
 * The catch block handles that error and prints a simple message instead of crashing.
 * The finally block always executes at the end whether an error came or not.
 */
