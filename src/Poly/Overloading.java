package Poly; // this file belongs to Poly package

public class Overloading { // public class declaration

    public  String run(int a, String thor ){ // non-static method taking int and String, returning String
        System.out.println(a+ " " + thor ); // prints the int and string with a space
        return thor ; // returns the String value back
    }
    public void  run(float a , Boolean done){ // overloaded non-static method taking float and Boolean
        System.out.println(a+ " " + done); // prints float value and boolean value
       // return done. toString();
    }


    public static void main (String [] law){ // main method where execution starts

        Overloading fu = new Overloading(); // making an objct of Overloading to call non-static methods

       fu. run(10,"Iron"); // calling first run method with int and String
       fu.run (400.00f,true); // calling second run method with float (f) and boolean
    }// Final green dot test with correct email
}

/*
 * Summary: This file covers non-static method overloading with different paramter types and return types.
 * One run() method takes an int and String, while the other run() takes a float and Boolean.
 * Inside main, we create an Overloading object and call both versions of run().
 * Java picks the right method at compile time based on the types of values we pass in.
 */
