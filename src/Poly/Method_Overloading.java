package Poly; // package declaration

public class Method_Overloading { // main class for this file


    public static int add(int a , int b ){ // static add method with 2 int parameters
        System.out.println("This is printing the method one with 2 paramter "); // message showing 2-arg method ran
        return a+ b; // returns sum of a and b
    }

    public static int add(int a , int b , int c){ // overloaded add method with 3 int paramters
        System.out.println("This is printing the method 2 with 3 paramter "); // message showing 3-arg method ran
        return a+b+c ; // retun sum of all three numbers

    }
    public static void main (String [] dj){ // main method to test add methods
        System.out.println(add(11,22)); // calls 2-argument add and prints result
        System.out.println(add(22,33,43)); // calls 3-argument add and prints result



    }
}

/*
 * Summary: This file covers method overloading by changing the number of parameters.
 * There are two static add() methods: one adds two integers and the other adds three integers.
 * In main, calling add with 2 or 3 numbers runs the matching method and prints the returned sum.
 * It is a simple example of compile-time polymorphism in Java.
 */
