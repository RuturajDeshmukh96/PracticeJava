package ExceptionHandling; // package for exception handling files

public class Gun { // creating Gun class
    public static void main (String[] args){ // main method to start the program
        int a = 10; // making int variable a = 10
        int  b = 0 ; // making int variable b = 0
        try { // try block checks code that might throw error
            System.out.println(a/b); // dividing by zero triggers ArithmeticException
        } catch (Exception e) { // catching the error in variable e
            System.out.println("There is an err in code"); // printng custom message when error happens
        }
    }
}

/*
 * Simple try and catch consept without using a finally block.
 * Two integer variables are declared before the try block, with b as zero.
 * When a/b runs inside try, Java throws an error and jumps to catch.
 * The catch block prints an error message so the program finishes safely.
 */
