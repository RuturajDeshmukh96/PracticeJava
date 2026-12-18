package inheritance; // package folder name

public class Base { // empty public class matching file name
}
interface One1 { // first interface with an abstract method
    void one1  (); // method without body, child class must write it
}
interface  Two2 { // second interface with another abstract method
    void Two1 (); // method declaration to be written by child class

}
class Final implements One1 , Two2{ // Final class uses both One1 and Two2 interfaces
    public void done () { // normal method inside Final class
        System.out.println("this  is now implemented two interfaces "); // printing message
    }
    @Override // tells compiler we are writing body for One1's method
    public void one1 () { // body of one1 method
        System.out.println("the overriding "); // prints overriding text
    }

    @Override // writing body for Two2's method
    public void Two1 () { // body of Two1 method
        System.out.println("this is also  overridding "); // prints second overriding text
    }
    public static void main(String [] args ){ // main methd starts program
        Final f1 = new Final(); // creating objct of Final class
        f1.done(); // calling done method
        f1.one1(); // calling one1 method
        f1.Two1(); // calling Two1 method
    }
}

/*
 * Study Note Summary:
 * This file shows multiple inheritance in Java using two interfaces (One1 and Two2).
 * Because a class cannot extend two classes, Final implements both interfaces instead.
 * It overrides both interface methods and calls all three methods from main.
 */