package Practice; // Practice package

import oops.Vehicle; // importing Vehicle from oops package (unused here)

public class Vehicle1 { // parent class Vehicle1

   protected String brand ; // protected brand name so child classes can access it
    protected int  year; // protected year field
    protected  double  price; // protected price field

    public Vehicle1 (String  brand , int year , double price){ // parent constructor setting common fields
        this.brand = brand ; // assigning brand
        this.price = price ; // assigning price
        this.year = year ; // assigning year
    }

    public void displayInfo() { // parent method to print vehicle details
        System.out.println("The brand name of car is : " + brand + "\nThe price of the car is : " + price + " \nThe years are : "  + year); // prints brand, price, and year
    }
}
class Car extends Vehicle1 { // child class Car extending Vehicle1
    int noOfDoor ; // extra field specific to Car
    public Car (String brand , int year , double price, int noOfDoor ){ // Car constructor
        super(brand , year , price ); // calling parent constructor using super
        this. noOfDoor = noOfDoor ; // setting number of doors for car
    }

    public void displayInfo() { // overiding parent displayInfo method
      //  System.out.println("The brand name of car is : " + brand + "\nThe price of the car is : " + price + " \nThe years are : "  + year + " \nThe doors in car are : " + noOfDoor);
       super.displayInfo(); // calling parent displayInfo first to reuse its print logic
        System.out.println("The doors in car are : " + noOfDoor); // printing car's extra door info
    }
}

class Motorcycle extends  Vehicle1 { // second child class extending Vehicle1
    boolean hasSidecar ; // extra field specific to Motorcycle
    public Motorcycle (String brand , int year , double price   , boolean hasSidecar){ // Motorcycle constructor
        super (brand , year , price ); // passing common values to parent constructor
        this. hasSidecar  = hasSidecar; // setting sidecar boolean


    }
    public void displayInfo() { // overriding displayInfo for Motorcycle
       super.displayInfo(); // printing parent fields via super
     //   System.out.println("The brand name of car is : " + brand + "\nThe price of the Motorcycle  is : " + price + " \nThe years are : "  + year + " \nIs this has sidecar : " + hasSidecar);
        System.out.println(" Is this has sidecar : " + hasSidecar); // printing sidecar status
    }

    public static void main(String[] args) { // main method starts program
       Vehicle1 v = new Vehicle1("Supraaa",2014,586300000.d); // creating parent Vehicle1 object
        Car c = new Car("Lamboo ", 2026,150000.d,4); // creating Car object
        Motorcycle m = new Motorcycle("Hondaa",2021,210000.d,true); // creating Motorcycle object

        // System.out.println(c);
       // System.out.println(m);
        System.out.println("\n"); // printing blank lines for spacing
        v.displayInfo(); // displaying Vehicle1 info
        System.out.println("\n"); // blank line separator
        c.displayInfo(); // displaying Car info
        System.out.println("\n"); // blank line separator
        m.displayInfo(); // displaying Motorcycle info

    }
}

/*
 * This file covers inheritance, super keyword, and method overriding consept.
 * Car and Motorcycle both extend Vehicle1, passing shared values up with super(...).
 * Each child overrides displayInfo() and uses super.displayInfo() so it does not repeat code.
 * In main, we make one object of each class and print all their details cleanly.
 */