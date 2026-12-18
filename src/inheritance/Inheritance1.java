package inheritance; // package name

public class Inheritance1 { // parent class
    public void Animal () { // method in parent class
        System.out.println(" the dog is a animal "); // printing animal statment
    }
}
class Dog extends Inheritance1 { // Dog child class inherits from Inheritance1
//    public void Animal (){
//        System.out.println("the dog is barking ");
//    }
    public void Bark (){ // child class method
        System.out.println("the dog is barking now "); // printing barking message
    }
    public static void main(String [] args ){ // main method where execution starts
        Dog p1 = new Dog (); // creating Dog object
        p1.Animal(); // calling inherited method from parent class
         p1.Bark(); // calling Dog's own method

        }
    }

/*
 * Study Note Summary:
 * This file shows single inheritance where Dog extends Inheritance1.
 * The Dog class gets the Animal() method from its parent and adds its own Bark() method.
 * In main, one Dog object calls both Animal() and Bark() becuase it has both.
 */
