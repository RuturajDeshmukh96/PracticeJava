package Scenario_Based; // package for scenario based programs

public class Encapsulation5 { // public class named Encapsulation5
    private String name ; // private varible so only this class can access name directly
    private int age ; // private int variable to store age
    public Encapsulation5 (String name){ // constructor that runs when object is created
        this. name = name ; // storing passed name into class variable
                this  . age = 23 ; // setting defult age to 23
    }
    public String setname (){ // method returning the name string
        return name ; // sends back name value
    }
    public String getname () { // getter method to read the private name
        return name ; // returning stored name
    }
    public static void main (String [] args){ // main method to run code
        Encapsulation5 p1 = new Encapsulation5 ("Ruturaj") ; // creating object p1 and passing name
        System.out.println(p1.setname ()); // calling setname and printing result
        System.out.println(p1.getname()); // calling getname and printing name
    }
}

/*
 * Summary: This programe shows basic encapsulation using private variables.
 * A constructor sets the name passed by user and keeps age as 23.
 * Public methods are used to return the private name value safely
 * when called from the main method using an object.
 */
