package Practice; // Practice package declaration
import ACCESS_MODIFIERS1.PROTECT ; // importing PROTECT class from another package
public class Protect extends PROTECT { // child class inheriting from PROTECT across packages
    public void  setName () { // method to display inherited protected variable
        System.out.println(name); // printing name varible from parent class
    }
    public static void main (String [] args ) { // main method starts here
        Protect n = new Protect(); // creating child class object
        n.setName(); // calling setName method on object
    }
    }

/*
 * This file practices the protected access modifier consept across two packages.
 * The Protect class extends PROTECT from ACCESS_MODIFIERS1 so it can access name.
 * Inside main, we make a Protect object and call setName to print that inherited field.
 * Without inheritance, a protected member from another package would not be reachable here.
 */

