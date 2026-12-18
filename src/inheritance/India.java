package inheritance; // package declaration

public class India { // grandparent class at top level
    public void run () { // method in India class
        System.out.println("This is the example of the Multilevel Inheritance "); // printing heading
        System.out.println("I am from India "); // printing country message
    }
}
class Maharashtra extends India { // parent class inheriting from India
    public void run1 (){ // method in Maharashtra class
        System.out.println("I am from Maharashtra "); // printing state message
    }
}
class Pune extends Maharashtra { // child class inheriting from Maharashtra (and India too)
    public void run2 () { // method in Pune class
        System.out.println("I am living in the Pune city "); // printng city message
    }
    public static void main (String [] arg ){ // main method starts program
        Pune p1 = new Pune(); // creating object of lowest child class Pune
        p1.run(); // calling grandparent class method
        p1.run1(); // calling parent class method
        p1.run2(); // calling Pune's own method
    }
}

/*
 * Study Note Summary:
 * This programe shows multilevel inheritance like a chain: India -> Maharashtra -> Pune.
 * Because Pune extends Maharashtra and Maharashtra extends India, Pune gets all methods.
 * Creating one Pune object lets us call run(), run1(), and run2() together.
 */
