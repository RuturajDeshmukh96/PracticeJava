package inheritance; // package name

public class Multiple { // empty public class matching file name
}
interface Drive { // first interface
    void move  () ; // abstract method to be written by implementing class
    default void move1 () { // default method with body inside interface
        System.out.println("this is from the interface "); // prints interface message
    }
}
interface Float{ // second interface
    void move () ; // abstract method with same name move()
}
class Hower implements Drive , Float{ // Hower class implements both Drive and Float interfaces

    @Override // writing implementation for move() from both interfaces
    public void move() { // method body for move()
        System.out.println("the multiple Inheritance in the java  "); // printing message
    }
    public static void main (String [] arg){ // main method starts program
        Hower p1  = new Hower(); // creating Hower object
        p1.move(); // calling overridden move() method
        p1.move1(); // calling defult method inherited from Drive interface
    }
        }

/*
 * Study Note Summary:
 * This programe shows multiple inheritance using two interfaces (Drive and Float) plus a default method.
 * Hower implements both interfaces and gives one body for the shared move() method.
 * It also inherits move1() directly from Drive without needing to override it.
 */