package oops; // package oops

import ClassObj.Employee; // unused import from ClassObj package

public class Encapsulation { // class showing basic data hiding

    private String car ; // private varible so outside class cant change it directly
    private int speed ; // private speed variable

    void setdetails (String a , int b ){ // setter-style method to put values into private variables

        car = a; // storing car brand
        speed = b ; // storing car speed
    }
    void printdetails (){ // method to display car and speed
        System.out.println("The car brand is  "  +car); // printing brand name
        System.out.println("The sepeed of car  is  "  +speed); // printng speed value
    }
 public static void main(String [] ags ) { // main method starts execution

     Encapsulation run  = new Encapsulation() ; // creating object of Encapsulation class

    run.setdetails("TOYOTA SUPRAA..! ", 252); // setting car and speed using method
     run.printdetails(); // printing details using method

 }
}

/*
 * Summary: Beginner example of hiding data inside a class using private variables.
 * Fields car and speed are kept private so they are accessed only through class methods.
 * setdetails() saves the brand and speed values, and printdetails() prints them out.
 * In main, an object named run is created and both methods are called in order.
 */