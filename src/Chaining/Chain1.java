package Chaining; // package folder name

public class Chain1 { // class for simple constructor chaining
    String name ; // instance variable to hold name
    double marks ; // instance variable to hold marks
    public Chain1 () { // defult constructor without arguments

        this("Ruturaj : ", 89.99); // calling parameterized constructor from here

        System.out.println("thiss is default constructor "); // prints after other constructor is done
    }
    public Chain1 (String name , double marks ){ // constructor with 2 parameters
        this.name = name ; // assigning parameter name to class variable
        this.marks = marks ; // assigning paramter marks to class variable
        System.out.println("this constrctor chaining =  " + "Name : "+ name + " \nMarks :  " + marks ); // printing name and marks
    }

    public static void main(String [] args ){ // starting point of program
        Chain1 c = new Chain1 (); // making new object using default constructor
    }
}

/*
 * Study Note Summary:
 * Here we practice constructor chaining between two constructors of the same class.
 * The no-arg constructor calls the 2-parameter constructor first using this().
 * It sets the name and marks variables and prints values from both constructors.
 */
