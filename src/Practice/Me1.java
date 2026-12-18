package Practice; // package Practice declaration

public class Me1 { // class Me1 starts here


    // ststic method Run can be called using class name
    public static void Run() {
        System.out.println("this is priniting the static method "); // prints static method message


    }
    // non-static method Walk needs an object
    public void Walk () {
        System.out.println("this is printing the non static method"); // prints non-static method message
    }
    public static void main (String [] bhag){ // main method (parameter named bhag instead of args)

        Me1.Run(); // calling static Run() using class name Me1
        Me1 p1 = new Me1(); // creating object p1 becuase Walk() is non-static
        p1.Walk(); // calling non-static Walk() using p1
    }
}
/*
 * This file compares calling a ststic method vs a non-static method.
 * Run() is static, so main calls it right away using Me1.Run().
 * Walk() is non-static, so we have to make an object p1 first becuase it belongs to an instance.
 * Also notice the args array in main can be named anything, like bhag here.
 */