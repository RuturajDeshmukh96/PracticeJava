package ExceptionHandling; // folder/package name for exception practice

public class Exception1 { // starting Exception1 class
    public static void main(String [] args ){ // main methd where execution begins
        try{ // putting risky division code inside try block
            int a = 10 ; // storing 10 in int a
            int b = 0 ; // storing 0 in int b
            System.out.println("The Answer is :" + a+b); // this joins string with a and b so no error here
            System.out.println("The Answer is     :" + a/b); // dividing a by 0 causes error here

        }catch (Exception e ){ // catching the exception objct if try fails
            System.out.println("SomeThing is wrong in this code "); // showing friendly error message
        }
        finally { // finally always runs after try and catch finish
            System.out.println("I am finnaly block, I dont care about the error I always run "); // printing finally message
        }
    }
}

/*
 * This file covers how try-catch-finally works when an error happens midway.
 * The first print statement runs fine because it only joins text and numbers.
 * Dividing by zero on the next line jumps straight into the catch block.
 * Finally block runs at last to show cleanup code always runs.
 */
