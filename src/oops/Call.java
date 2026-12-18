package oops; // package name
 abstract  class Abs1{ // abstract class with one incomplete method
    public abstract void startEngine (); // abstract method has no body

    }
public class Call extends Abs1{ // Call class inherits from Abs1
    public static void main (String [] args ){ // main method where program starts

        Abs1 obj = new Call(); // making Call objct and storing in Abs1 reference
obj.startEngine(); // calling the startEngine method

    }
    @Override // overriding abstract method from parent class
    public void startEngine (){ // writing actual code for startEngine

        System.out.println("lock up"); // prints text on console

    }
}

/*
 * Summary: Simple example of an abstract class and overriding in Java.
 * Abs1 defines an abstract method startEngine() without any body.
 * Call extends Abs1 and gives the real implementation of startEngine().
 * Inside main, an object of Call is created and startEngine() runs to print "lock up".
 */
