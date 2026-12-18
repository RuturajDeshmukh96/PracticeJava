package inheritance; // package folder name

public class Heirachy2 { // parent base class
    public void base () { // method inside parent class
        System.out.println("this is the base class "); // printing base class message
    }
}
class Truth extends Heirachy2{ // first child class extending Heirachy2
    public void truth (){ // method inside Truth class
        System.out.println("this is frist child "); // printing first child text
    }
}
class False extends Heirachy2 { // second child class also extending Heirachy2
    public void wrong() { // method inside False class
        System.out.println("this is second child "); // printing second child text
    }
    public static void main(String [] args ){ // main method where program begins
        Truth t1 = new Truth(); // creating object of first child class
        t1.base(); // calling parent class method using t1
        t1.truth(); // calling Truth's own method
        False f1 = new False(); // creating object of second child class
        f1.wrong(); // calling False's own method
    }
}

/*
 * Study Note Summary:
 * Another example of hierarchical inheritance consept with one parent and two children.
 * Truth and False both inherit the base() method from Heirachy2.
 * Main creates objects for Truth and False to print messages from parent and child classes.
 */