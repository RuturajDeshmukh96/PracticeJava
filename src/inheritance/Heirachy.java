package inheritance; // package name

public class Heirachy { // parent class at the top of hierarchy
    public void Super(){ // method in parent class
        System.out.println("this is the main base class Heirachy "); // prints base class message
    }
}
class Dog2 extends Heirachy{ // first child class inheriting from Heirachy
    public void Dog () { // method inside Dog2 child class
        System.out.println("this is printing the 1st child of the Heirachy "); // prints Dog2 message
    }
}
class cat extends Heirachy { // second child class also inheriting from Heirachy
    public void animal () { // method inside cat child class
        System.out.println("this is printing the 2nd child of the Heirachy "); // prints cat message
    }
    public static void main(String [] args ){ // main method starts execution
        cat p1 = new cat () ; // creating object of cat class
        p1.Super(); // calling parent method using cat objct
        Dog2 p2 = new Dog2() ; // creating object of Dog2 class
        p2.Dog() ; // calling Dog2's own method
        p1.animal(); // calling cat's own methd
    }
}

/*
 * Study Note Summary:
 * This file covers hierarchical inheritance where one parent has two child classes.
 * Both Dog2 and cat extend the same parent class Heirachy.
 * In main, we make objects of both children and call parent and child methods.
 */