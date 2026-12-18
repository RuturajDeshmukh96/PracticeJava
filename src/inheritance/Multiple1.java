package inheritance; // package name

public class Multiple1 { // parent class
    public void run() { // method in Multiple1 class
        System.out.println("This is the example of the Heirachical Inheritance "); // prints parent message
    }
}
interface Run { // first parent interface
    void coin () ; // abstract method coin()
 default void coin1 () { // default method with body in Run interface
     System.out.println("This is the frist Interface (Parent_1)"); // prints interface 1 message
 }
    }
interface Run1 { // second parent interface
    void coin2 () ; // abstract method coin2()
    default void coin3 () { // default method with body in Run1 interface
        System.out.println("This is the second Interface (Parent_2)"); // prints interface 2 message
    }
}
class Done extends Multiple1 implements Run ,Run1 { // hybrid inheritance: extends 1 class and implements 2 interfaces
    public void coin4 (){ // Done's own method
        System.out.println("This is the Child class"); // prints child message
    }
    public static void main(String [] args ){ // main method starts program
       // Multiple1 m1 = new Multiple1();

        Done d1 = new Done  (); // creating object of Done class
        d1.run(); // calling method inherited from Multiple1 class
        d1.coin1(); // calling default method from Run interface
        d1.coin3(); // calling default method from Run1 interface
        d1.coin4(); // calling Done's own method
        System.out.println("Now Printing the Overridding Methods "); // heading before calling overridden methods
        d1.coin(); // calling overridden coin() methd
        d1.coin2(); // calling overridden coin2() method
    }
    @Override // overriding coin() from Run interface
    public void coin () { // body of coin()
        System.out.println("Overridding the coin method"); // prints coin message

        run(); // calling parent class run() method from inside coin()
    }
    @Override // overriding coin2() from Run1 interface
    public void coin2 () { // body of coin2()
        System.out.println("Overridding the coin2 method   "); // prints coin2 message
    }
}

/*
 * Study Note Summary:
 * This file shows hybrid inheritance: Done extends Multiple1 and implements Run and Run1.
 * It inherits run() from the class, default methods coin1() and coin3() from interfaces,
 * and writes bodies for coin() and coin2(). Notice coin() also calls run() inside it.
 */
