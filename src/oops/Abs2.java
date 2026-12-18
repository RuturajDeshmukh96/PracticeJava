package oops; // grouping this file inside oops folder

public abstract class Abs2{ // abstract class cant have its object made directly
    public Abs2 () { // constructor of abstract class, runs when child object is created

    }
    public abstract void rutu(); // abstract methd without body, child class has to write it
}
class Call1 extends Abs2 { // child class inheriting from Abs2
    public static void main(String[] args) { // main method where programe starts running
        Abs2 p1 = new Call1(); // parent reference holding child object
   p1.rutu(); // calling the overridden method
    }
    @Override // telling java we are overriding parent method

    public void rutu() { // giving body to the abstract method here
        System.out.println(" this is abstaction  "); // printing message on screen
    }
}

/*
 * Summary: This file covers the basic consept of abstraction in Java using an abstract class.
 * Here Abs2 has a constructor and one abstract method rutu() with no body.
 * The child class Call1 extends Abs2 and gives the actual code inside rutu().
 * In main, we create a Call1 object using Abs2 reference and call the method.
 */