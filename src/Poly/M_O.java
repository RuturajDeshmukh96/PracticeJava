package Poly; // this file is inside Poly package

public class M_O { // public class named M_O
//    int  a = 10 ;
//    int b = 20 ;
//    int c = 30 ;
//    int d = 40 ;
//
    public static int run (int  a , int b, int c ){ // static method taking 3 ints and returning their sum
        return a+b+c ; // adds a, b, c and sends back the ans
    }
    public static int run (int c, int d  ) { // overloaded static method taking 2 ints
        return  d+ c ; // adds c and d and returns result
    }
    public static void main (String [] args ){ // main method where execution starts


       int a= M_O.run(32,153,22); // calling 3-param run using class name and storing result in varible a
        System.out.println(a); // printng value of a
    int b = M_O.run(112,34); // calling 2-param run and storing result in b
         System.out.println(b); // prints value of b

    }

}

/*
 * Summary: This program shows static method overloading with different parameter counts.
 * The run() method is written twice: once with 3 integer parameters and once with 2.
 * In main, both versions are called using the class name M_O and their answers are stored and printed.
 * It helps understand how return values and overloaded static methods work together.
 */
