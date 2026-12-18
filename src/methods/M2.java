package methods; // package name

public class M2 { // public class declaration

    public static void Rain ( ){ // static method with no paramters

        System.out.println("this is the static method "); // prints message from static method
    }
    public void Rock (int a , String b){ // non-static method taking an int and a String
        System.out.println("this is printing the non static "); // prints message from non-static method

    }
    public static void main (String [] args ){ // main method where execution begins

        M2.Rain(); // calling static method Rain directly with class name M2

        M2 R  = new M2(); // creating an objct R of class M2
        R.Rock(11,"Ruturaj"); // calling non-static method Rock using object R and passing values
    }
}

/*
 * Summary: This file practices calling static vs non-static methods in Java.
 * Rain() is static so it runs directly via M2.Rain() without creating any object.
 * Rock() is non-static and takes two parameters, so we create an M2 object R to call it.
 * Overall it reinforces how static and instance methods are called from main.
 */
