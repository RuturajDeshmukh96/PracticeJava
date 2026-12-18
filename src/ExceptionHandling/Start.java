package ExceptionHandling; // package name for this file

public class Start { // class Start defined here
    public static void main(String[] args) { // main method where program begins
        try { // try block wraps code that might fail
            int a = 10 ; // first number a = 10
            int b = 0 ; // second number b = 0
            System.out.println(a/b); // trying to divide a by b

        } catch (Exception e) { // catch block handles the error if try fails
            System.out.println(" the err is in the  code "); // prints simple error text
            System.out.println(e); // prints exception type and reason

        }
    }
}

/*
 * A short program showing how try and catch prevent sudden crashes.
 * Dividing 10 by 0 inside try throws an ArithmeticException.
 * The catch block catches it in e and prints a message plus the error name.
 * This helps us see what went wrong without stopping the whole programe badly.
 */
