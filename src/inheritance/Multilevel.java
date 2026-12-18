package inheritance; // package name
public class Multilevel { // top parent class (grandparent)
    public void eat () { // method in Multilevel class
        System.out.println("the base class "); // printing base class message
    }
}
class Dog1 extends Multilevel { // middle class extending Multilevel
    public void dog () { // method in Dog1 class
        System.out.println(" the dog is eating food "); // printing dog message
    }
}
class baby extends Dog1 { // child class extending Dog1
    public void baby1(){ // method in baby class
        System.out.println(" the baby dog   is  sleeping "); // printing baby dog message
    }
    public static void main(String [] arg ){ // main method starts program
     baby p1 = new  baby (); // making object of baby class
     p1.baby1(); // calling baby's own method
     p1.dog(); // calling Dog1's method (parent)
     p1.eat(); // calling Multilevel's method (grandparent)
    }
}

/*
 * Study Note Summary:
 * This is a 3-level multilevel inheritance example: Multilevel -> Dog1 -> baby.
 * The baby class inherits methods from both Dog1 and Multilevel.
 * Using a single baby objct in main, we call baby1(), dog(), and eat() in order.
 */
