package Practice; // package declaration

class Over1 // class with overloaded static methods
{
    // first Run method taking two int parameters
    static void  Run(int a ,int b ){
        System.out.println("this is printing the int values class"); // prints label
        System.out.println(a +b ); // adds a and b and prints sum
    }
    // second Run method taking one String parameter (method overloding)
    static void Run(String fun){
        System.out.println("this is printing the strings"); // prints string label
    }
}
class Demmo { // driver class containing main
    public static void main(String[] raj) { // main method starts here
        System.out.println("now this displays  the output"); // prints starting text

        Over1.Run(2, 3); // calls the int version of Run with 2 and 3
        Over1.Run("Ruturaj"); // calls the String version of Run with "Ruturaj"

    }
}
/*
 * This file shows static method overloding in Java using class Over1.
 * Both methods have the same name Run, but they take diffrnt parameter types.
 * One Run takes two ints and prints their sum, while the other takes a String.
 * Inside Demmo's main, Java picks the right Run method based on the arguments passed.
 */