package oops; // grouping inside oops package

public class MainClass { // class with constructor and 3 fields
    int a; // first number variable
    int b; // second number variable
    String yz; // string variable

    public MainClass(int a, int b, String yz) { // constructor taking 2 ints and a String
        this.a = a; // saving a
        this.b = b; // saving b
        this.yz = yz; // saving yz
        System.out.println(a + " " + b + " " + yz); // printing all three values
        System.out.println("This is from the  Constructor "); // constructor message
    }
}

interface Magic1 { // interface with one abstract and one default method
    public void manu(); // abstract methd manu

    default void manu_1() { // default method with body inside interface
        System.out.println("This is from the default method"); // prints message
    }
}

class SubClass implements Magic1 { // class implementing Magic1 interface

    public static void main(String[] args) { // main method starts program
        MainClass obj = new MainClass(12, 13, "done"); // making MainClass objct

        System.out.println("-------------------"); // separator line

        SubClass sub = new SubClass(); // creating SubClass object
        sub.manu(); // calling overridden manu method
        sub.manu_1(); // calling overridden manu_1 method
    }

    @Override // overriding abstract method from Magic1
    public void manu() {
        System.out.println("This is overridden manu method!"); // prints new message
    }

    @Override // overriding default method from Magic1
    public void manu_1() {
        System.out.println("This is overridden manu_1 method!"); // prints overridden message
    }
}

/*
 * Summary: This file practices constructors alongside interface implementation and overriding.
 * MainClass sets three values inside its constructor and prints them when created.
 * Magic1 interface defines an abstract method manu() and a default method manu_1().
 * SubClass implements Magic1, overrides both methods, and runs everything inside main.
 */