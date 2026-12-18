package ExceptionHandling; // package declaration

public class Handle { // class Handle starts here
    public static void main(String[] args) { // main method entry point


        try { // try block to watch for runtime errors
            int a = 10; // storing value 10 in a
            int b = 0; // storing value 0 in b
            System.out.println(a / b); // dividing by 0 throws error here
        }catch (Exception e ){ // catch block holds the exception in e
            System.out.println("something is wrong in this code"); // telling user something went wrong
            System.out.println(e); // printing the actual exception details
        }
        finally { // finally block always exicutes at the end
            System.out.println("This is the finally block and always run : "); // printing final statment
        }
    }
}

/*
 * This code shows try, catch, and finally along with printing the exception object.
 * Trying to divide 10 by 0 creates an ArithmeticException inside try.
 * The catch block prints both a custom message and the exception info stored in e.
 * Then the finally block runs at the end no matter what happened above.
 */