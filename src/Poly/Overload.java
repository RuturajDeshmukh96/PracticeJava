package Poly; // package name

public class Overload { // public class named Overload

public static int add (int a, int b ){ // static method to add 2 integers
    System.out.println("calling the addding method with 2 parameter  "); // prints message for 2-param method
    return a + b; // returns sum of a and b
}

public static int add (int a , int  b ,int c ){ // overloaded static method to add 3 integers
    System.out.println("calling the methid with 3 parameter "); // prints mesage for 3-param method
    return a + b + c ; // sends back total of a, b, and c

}
public static void main (String [] gnya ){ // main method where program runs
  System.out.println(add(12,21)); // calls 2-param add and prints ans
    System.out.println(  add(12,23,34)); // calls 3-param add and prints ans

}
}

/*
 * Summary: This programe is a simple example of method overloading with static methods.
 * Two add() methods share the same name, one taking 2 int values and the other taking 3 int values.
 * Inside main, both methods are called and their returned totals get printed to the screen.
 * This shows how Java chooses the right method based on how many paramters are passed.
 */


