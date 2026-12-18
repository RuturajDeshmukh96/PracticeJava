package oops; // package oops

public class SmartPhone { // class representing a phone and its battery
    private String phoneModel; // private phone model name
    private int batteryLevel; // private battery percentage

    public SmartPhone(String phoneModel) { // constructor setting model and 100% battery
        this.batteryLevel = 100; // starting battery is full at 100
        this.phoneModel = phoneModel; // storing phone model
        System.out.println("New Phone Bought: " + phoneModel); // printing bought message

    }

    public String getPhoneModel() { // getter for phoneModel
        return phoneModel; // returns model string
    }

    public int getBatteryLevel() { // getter for batteryLevel
        return batteryLevel; // returns battery percent
    }

    public void drainBattery(int usedPercent) { // method to reduce battery when phone is used
        batteryLevel = batteryLevel - usedPercent; // subtracting used battery
        if (batteryLevel < 0) { // checking if battery went below 0
            batteryLevel = 0; // keeping battery at minimum 0
            System.out.println("Battery drained. Remaining: " + batteryLevel + "%"); // prints 0% drained message
        }else { // if battery is still 0 or above
            System.out.println("battery is remaining " + batteryLevel); // printng remaining battery
        }
    }

    public void chargePhone(int chargePercent) { // method to charge the phone
        batteryLevel = batteryLevel + chargePercent; // adding charge percent
        if (batteryLevel > 100) { // checking if battery crossed 100%
            batteryLevel = 100; // capping battery at 100%
            System.out.println("Battery is FULL! 💯"); // full battery message
        } else { // if battery is still 100 or below
            System.out.println( " Phone charged. Current: " + batteryLevel + "%"); // prints current percent
        }
    }

    public static void main (String [] args ){ // main methd starts program
        SmartPhone x = new SmartPhone(" OnePlus x "); // creating SmartPhone object x
        x.drainBattery(40); // draining 40% battery (100 -> 60)
        x.drainBattery(90); // draining 90% battery (60 - 90 -> capped to 0)
        x.chargePhone(150 ); // charging 150% (0 + 150 -> capped to 100)
       System.out.println( "The final battry level "+ x.getBatteryLevel()); // printing final battery level

    }
}

/*
 * Summary: This file models a SmartPhone with private fields and safe battery limits (0 to 100).
 * The constructor starts batteryLevel at 100, and getters return the model and battery level.
 * drainBattery() subtracts usage without dropping below 0, while chargePhone() caps at 100.
 * In main, we create a OnePlus x object, drain it twice, charge it, and print the final level.
 */