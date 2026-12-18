package Poly; // this file belongs to Poly package

public class Methodoverloading { // public class declaration

    public static void Rutu (int a , int b){ // static method taking two int numbers
        System.out.println("This is prrinting the frist parameter :" + a+" " + b) ; // prints both integers

    }
    public static void Rutu(String c, String d ){ // overloaded static method taking two Strings
        System.out.println("this is the second parameter: " +c +d); // joins and prints both strings
    }
public static void main(String [] raje ){ // main method where program begins
        Rutu(22,33); // calling int version of Rutu methd
        Rutu("this ","run "); // calling String version of Rutu method


}

}

/*
 * Summary: This program practices static method overloading with different data types.
 * Both Rutu methods have the same name and take two inputs, but one takes ints and one takes Strings.
 * In main, we call Rutu directly without making an object becuase both methods are static.
 * Java automatically matches the call to the right method based on the argument types.
 */
