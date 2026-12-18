package DSA; // package name

import oops.Abs2; // unused import from oops package

import java.util.ArrayList; // importing ArrayList collection class

// class whose objects we will store inside ArrayList
public class Arry2_D {
    String name ; // variable to hold name
    // constructor to set name when object is created
    public Arry2_D(String name ){
        this.name = name ; // assigning passed name

    }
}
// another class in same file containing main method
class Run {
    // main method starts execution
    public static void main (String [] args ){
        // making ArrayList that holds Arry2_D objects
        ArrayList<Arry2_D> Ro = new ArrayList<>();
        // creating three Arry2_D objects with names A, B, C
        Arry2_D a = new Arry2_D("A");
        Arry2_D b = new Arry2_D("B");
        Arry2_D c = new Arry2_D("C");

        // adding all three objects into the ArrayList
        Ro.add(a);
        Ro.add(b);
        Ro.add(c);

        // for-each loop to go through every objct in Ro
        for (Arry2_D p : Ro ) {
            System.out.println(p.name); // printing name field of each elemnt
        }
    }
}

/*
 * This file shows how to store custom class objects inside an ArrayList.
 * Arry2_D is a small class with a name field and a constructor.
 * In Run.main we create three objects and add them to ArrayList Ro.
 * Then a for-each loop prints the name from every stored object.
 */