package oops; // package declaration
public class CC { // class for copy constructor practice
    String name; // variable to hold name
    int age  ; // varible to hold age
    public  CC (String name , int age ){ // constructor with parameters
        this.name = name ; // storing name
        this.age = age ; // storing age
    }
    public CC (CC N  ){ // copy constructor taking CC object N
        this. name = N.name ; // copying name from N
        this. age = N .age ; // copying age from N
    }
    public void show (){ // method to print name and age
        System.out.println("name - " + name + "  : age  " + age ); // output statement
    }
    public void reduce (int reduceage){ // method to decrease age
        age =  age  - reduceage ; // subtracting reduceage from age
    }
}
class Run4 { // runner class containing main
    public static void  main (String []args ){ // program entry point
        CC r1 = new CC("Rutu",18); // creating first object r1
        CC r2 =  new CC (r1); // creating r2 as a copy of r1
        System.out.println("Start..."); // printing start heading
        r1.show(); // showing r1 values
        r2.show(); // showing r2 values
        System.out.println("Reducing the age by -1  "); // message before changing r1
        r1.reduce(1); // reducing r1's age by 1 (r2 stays same becuase it's separate)
        System.out.println("final "); // printing final heading
        r1.show(); // r1 now has age 17
        r2.show(); // r2 still has age 18
    }

}

/*
 * Summary: This file explains how a copy constructor works and creates an independent copy.
 * CC has a normal constructor and a copy constructor that copies name and age from another CC object.
 * When r2 is copied from r1 and later r1's age is reduced, r2 keeps its own original age 18.
 * This proves both objects have separate memory and changing one does not affect the other.
 */