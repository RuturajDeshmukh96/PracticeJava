package CollectionFrameworks; // package declaration

import java.util.ArrayList; // importing ArrayList from java.util

public class ArrayLST { // class with a name field and main method in same class
    String name ; // varible to store name
    public ArrayLST (String name ) { // constructor to set name
        this.name = name ; // assigning name paramter to instance variable
    }
    public static void main (String [] args ) { // main method starts here
        ArrayList<ArrayLST> Duck = new ArrayList<>(); // making ArrayList of ArrayLST objects
        ArrayLST a = new ArrayLST("Soham"); // creating first object
        ArrayLST b = new ArrayLST("Rutu"); // creating second object
        ArrayLST c = new ArrayLST("Done "); // creating third object

        Duck.add(a); // adding object a to Duck list
        Duck.add(b); // adding object b to Duck list
        Duck.add(c); // adding object c to Duck list

        for(ArrayLST P : Duck) { // looping over every object in Duck
            System.out.println(P.name); // printing name stored in each object
        }
    }
}

/*
 * Main concept: Putting objects of a class into an ArrayList inside the same class.
 * This program creates three ArrayLST objects with names, adds them into
 * the Duck ArrayList, and then prints each object's name using a for-each loop.
 * Simple practice for storing custom objects in a list.
 */
