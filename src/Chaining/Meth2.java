package Chaining; // package declaration

public class Meth2 { // class for method chaining practice
    String name ; // variable for student name
    int age ; // variable for age
    float marks ; // variable for marks
    boolean pass ; // boolean variable for true or false
    public  Meth2 m1 (String name ) { // method 1 takes name and returns Meth2 object
        System.out.println("Frist method of class - name : "+name ) ; // prints name
        return this ; // returns current object for chaining
    }
    public Meth2 m2 (int age ){ // method 2 takes age
        System.out.println("Second method of class - age : "+ age ); // prints age
        return this ; // returns same object
    }
    public Meth2 m3 (float marks ){ // method 3 takes marks
        System.out.println("Third method of class - marks : " + marks  ); // prints marks
        return this ; // returns same object
    }
    public Meth2 m4 (boolean pass) { // method 4 checks pass or fail
        System.out.println("Fourth method of the class - pass or fail : "+ pass); // prints boolean value
        if (pass){ // checking if pass is true
            System.out.println("Pass"); // prints Pass when true
        }  else { // runs when pass is false
                System.out.println("fail"); // prints fail
        }

        return this ; // retun current object at the end
    }
    public static void main (String [] args ){ // main method to run program
        Meth2 m = new Meth2 (); // creating Meth2 object
        m.m1("Ruturaj").m2(22).m3(89.00f).m4(true ); // chaining all 4 method calls in one statment
    }
}

/*
 * Study Note Summary:
 * This file shows how method chaining works along with an if-else check.
 * Every method returns 'this', allowing m1, m2, m3, and m4 to be chained together.
 * In the last method, it also checks a boolean variable to print Pass or fail.
 */
