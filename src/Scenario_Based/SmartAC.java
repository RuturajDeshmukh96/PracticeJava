package Scenario_Based; // package name

public class SmartAC { // public class SmartAC
    private String brandName; // private varible to store AC brand name
    private int temperature; // private int to store AC temperature

    public SmartAC(String brandName) { // constructor runs when SmartAC object is created
        this.brandName = brandName; // saves passed brandName into class field
      this.temperature = 24; // sets starting default temperature to 24
        System.out.println("AC turned ON. Brand: " + brandName); // prints AC turned on message

    }

    public String getBrandName() { // getter method to read brandName
        return brandName; // sends back brandName

    }

    public int getTemperature() { // getter method to read temperature
        return temperature; // retuns current temperature
    }


    public int setTemperature(int newtemp) { // setter method with range check for temperature
        if (newtemp > 16) { // checks condition on newtemp
            newtemp = 16; // sets newtemp to 16
            System.out.println("Too cold! Locking to 16°C"); // prints cold limit message
        } else if (newtemp > 30) { // checks if newtemp is above 30
            newtemp = 30; // locks newtemp to 30
            System.out.println("Too Hot ! Locking to 30°C"); // prints hot limit message
        } else { // runs if neither above condition matched
            temperature = newtemp; // updates temperature variable
            System.out.println("Temperature set to: " + temperature); // prints updated temp
        }
        return newtemp; // returns the temp value
    }
    public static void main(String[] args) { // main method starts here
        SmartAC p1 = new SmartAC("Voltas "); // creating SmartAC object with brand Voltas
        //  System.out.println("Initial Temp: " + p1.getTemperature() + "°C\n");
        System.out.println(p1.getTemperature()); // printing initial temperature
        //   System.out.println()
        p1.setTemperature(12); // calling setTemperature with 12
        p1.setTemperature(45); // calling setTemperature with 45
        p1.setTemperature(22); // calling setTemperature with 22
        System.out.println("Final AC Temp: " + p1.getTemperature() ); // printing final stored temperature
    }
    }

/*
 * Summary: This program shows encapsulation using private AC fields and getters/setters.
 * When a SmartAC object is created, constructor sets brand and 24 degree temp.
 * setTemperature checks conditions before updating and returns the value,
 * while main tests diffrent temperature inputs and prints final temp.
 */

