package Chaining; // package name

public class ChainC { // class to practice constructor chaining
    int salary ; // variable to store salary
    String name ; // variable to store name

    public ChainC () { // default constructor


        this("Don " , 0 ); // calling the second constructor with default values
        System.out.println("the frist (Deault ) constructor "); // printing message from default constructor

    }


    public ChainC (String name, int salary ) { // parameterized constructor
        this.name = name ; // storing name in object field
        this.salary = salary ; // storing salary in objct field
        System.out.println("the frist constructor " + name + salary ); // prints name and salary together
    }

    public static void main(String [] args ){ // main method to run code
        ChainC c = new ChainC() ; // creating object calls default constructor first

    }
}

/*
 * Study Note Summary:
 * A simple example of constructor chaining inside the ChainC class.
 * The empty constructor calls the parameterized constructor using this("Don ", 0).
 * This helps set starting values in one place and prints both constructor outputs.
 */
