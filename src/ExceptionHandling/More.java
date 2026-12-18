package ExceptionHandling; // package name

public class More { // declaring class More
    public static void main(String [] args ){ // main method starts program
        try{ // risky code goes inside try
            int  a = 10 ; // variable a is 10
            int  b =0 ; // variable b is 0
            System.out.println(a/b); // divide by zero causes error becuase math doesnt allow it
        }catch (Exception e ){ // catch runs if try throws an exception
            System.out.println("The err is held in this code "); // printing error info
        }
        finally { // finally block runs every time after try-catch
            System.out.println("The finalllly block it doesn't care about err it always  run "); // printing final messge
        }
    }
}

/*
 * Basic practice program for handling divide by zero errors in Java.
 * Inside try, it tries to divide 10 by 0 which fails at runtime.
 * The catch block catches that exception and prints a short warning line.
 * Finally block runs after everything to confirm it always executes.
 */
