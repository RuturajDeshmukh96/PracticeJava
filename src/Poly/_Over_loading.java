package Poly; // belongs to Poly package

public class _Over_loading { // public class declaration


//    public static int Rutu(int a , int b ){
//        System.out.println("1st parameter ans ");
//        return a * b ;
//    }
//
//    public static int Rutu(int a ,int b, int c){
//        System.out.println("2nd paramter ans ");
//        return a+b*c;
//
//    }
//    public static void main (String [] args ){
//        System.out.println(Rutu(22,56));
//        System.out.println(Rutu(11,100,50));
//    }
    public static int Rav(int a , int b ,int c ){ // static method taking 3 ints
        System.out.println("This is printing 1st parameter "); // prints label message
        return a*b-c; // calulating a*b-c and returning the int result
    }
     public static String Raw(String e, String f , String g  ){ // static method taking 3 Strings
        System.out.println("This is printing 2nd parameter using String"); // prints label for string method
        return e+f+g; // joins all three strng values and returns combined string
     }
     public static void main (String [] raj){ // main method where execution begins
        System.out.println(Rav(55,56,10)); // calling Rav with 3 numbers and printing returned ans
        System.out.println(Raw("Ruturaj",  "Shahu",  "Deshmukh")); // calling Raw with 3 strings and printing result
     }


}// this is the overloading

/*
 * Summary: This file practices static methods with different parameter types and return types.
 * Rav takes three integers and returns a*b-c, while Raw takes three Strings and joins them together.
 * Notice the commented-out Rutu methods at the top were an earlier method overloading practice.
 * Inside main, both active methods are called directly and their returned outputs are printed.
 */
