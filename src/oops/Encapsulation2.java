package oops; // package declaration

public class Encapsulation2 { // class practicing getters, setters and constructor
    public String getName() { // getter for name
        return name; // returns current name
    }

    public void setName(String name) { // setter to update name
        this.name = name; // assigns new name to object's variable
    }

    private String name ; // private name variable
    private int roll; // private roll number variable


    public int getRoll() { // getter for roll
        return roll; // returns roll number
    }

    public void setRoll(int roll) { // setter to change roll number
        this.roll = roll; // saves roll value
    }

    public Encapsulation2 (String name , int roll ) { // constructor to set name and roll at object creation
        this.name = name ; // storing name
        this.roll= roll; // storing roll
        System.out.println("This is from the constructor"); // message showing constructor exicutes
    }

    public static void main (String [] args ){ // main methd where program begins
        // creating Encapsulation2 object using constructor
        Encapsulation2 p1 = new Encapsulation2 ("rutu0" +
                "", 78);
        System.out.println("Name is: " + p1.getName()); // getting and printing name
        System.out.println("Roll is: " + p1.getRoll());    } // getting and printing roll
}

/*
 * Summary: This file shows how to use private variables along with getters, setters and a constructor.
 * name and roll are private so outside code uses getName(), setName(), getRoll() and setRoll().
 * The constructor sets both values when the object is made and prints a message.
 * In main, we create p1 and print both name and roll using the getter methods.
 */
