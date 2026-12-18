package Chaining; // package name for chaining practice files

public class Chaain1 { // class showing method chaining with return this
    String name ; // variable for name
    int age ; // varible for age
    float marks ; // variable for marks
    String pass ; // variable for pass status
    public Chaain1 m1 (String name) { // first method taking name and returning current object
        System.out.println(" The frist methood  - Name : " + name); // printing the name
        return this ; // returning same object so we can call next method
    }
    public Chaain1 m2 (int age ) { // second methd taking age
        System.out.println(" The second methood  - age : " + age ); // printing the age
        return this ; // returning current object for chaining
    }
    public Chaain1 m3  (float marks ){ // third method taking float marks
        System.out.println(" The third methood - marks : " + marks ); // printing the marks
        return this ; // sending back this object
    }
    public  Chaain1 m4 (String pass) { // fourth method taking pass or fail text
        System.out.println(" The fourth methood - pass or fails : " + pass); // printing pass status
        return this ; // returning this object again
    }
    public static void main (String [] args ){ // main method where execution starts
        Chaain1 c = new Chaain1 (); // creating object of Chaain1
        c.m1("Ruturaj").m2(22).m3(89.00f).m4("pass"); // calling all four methods in one single line
        System.out.println("The Method Chaining is running smoothly "); // final print statment
    }
}

/*
 * Study Note Summary:
 * This file covers method chaining in Java using the 'this' keyword.
 * Each method prints a student detail and returns 'this' (the same object),
 * which lets us join multiple method calls together in a single line.
 * Calling m1, m2, m3, and m4 one after another prints all details cleanly.
 */


