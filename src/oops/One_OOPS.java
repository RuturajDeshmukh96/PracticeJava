package oops; // package oops

public class One_OOPS { // blueprint class representing a pen

    String Colour ; // varible for pen colour
    String Type ; // variable for pen type
    int Count ; // variable for how many pens

    public void One () { // method printing an intro line
            System.out.println("Lets Write Something Using PEN "); // prints message
    }
    public void type () { // method to print all details of current pen object
        System.out.println("Type = " + this.Type); // prints this object's Type
        System.out.println("Color = " + this.Colour); // prints this object's Colour
        System.out.println("Count of pens = " + this.Count); // prints this object's Count
    }
}
class Two_OOPS { // main class to create and use pen objects

    public static void main(String[] args) { // main method starts program
        One_OOPS pen = new One_OOPS() ; // creating first object named pen
        pen.Colour= "Red"; // setting Colour for pen
        pen.Type="Gel Pen"; // setting Type for pen
        pen.Count= 2 ; // setting Count for pen

        pen.One(); // calling One() on pen
        pen.type(); // calling type() to print pen details

     // ------------------------------------------------
        System.out.println("------------------------------\n------------------------------"); // divider line
        One_OOPS pen2 = new One_OOPS() ; // creating second separate object pen2
        pen2.Colour= "Black"; // setting Colour for pen2
        pen2.Type="Ball Pen"; // setting Type for pen2
        pen2.Count= 5 ; // setting Count for pen2

        pen2.One(); // calling One() on pen2
        pen2.type(); // calling type() to print pen2 details
    }
}

/*
 * Summary: Beginner example of classes, objects and the 'this' keyword in Java.
 * One_OOPS acts as a template for a pen with Colour, Type and Count fields plus two methods.
 * In Two_OOPS main method, two separate objects (pen and pen2) are made with different values.
 * Calling type() on each objct prints its own stored details using this.Type, this.Colour and this.Count.
 */