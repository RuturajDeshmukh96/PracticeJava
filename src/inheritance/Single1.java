package inheritance; // package folder name

public class Single1 { // parent class
    public void One  (){ // method in parent class
        System.out.println("the parent class"); // prints parent message
    }
}
class Double1 extends Single1 { // child class inheriting from Single1 (single inheritance)
    public void Two  () { // method in child class
        System.out.println("this child class"); // prints child message
    }
    public static void main(String [] args ){ // main method starts program
        Double1 p1 = new Double1(); // creating object of Double1 child class
        p1.Two(); // calling child class's own method
        p1.One(); // calling parent class method inherited via extends
    }
}

/*
 * Study Note Summary:
 * This is the simplest example of single inheritance in Java.
 * Double1 extends Single1, so it automatically gets the One() method from Single1.
 * Creating a Double1 objct lets us call both Two() and One() in main.
 */