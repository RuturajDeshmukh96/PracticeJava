package CollectionFrameworks; // package declaration

import java.util.ArrayList; // importing ArrayList class

public class Array3 { // class Array3 holding a name field
    String name ; // instance varible for storing name

    public Array3 (String name ){ // constructor taking name paramter
        this.name = name ; // assigning passed name to object's name
    }
}
class Done1 { // class containing main method to test Array3
    public static void main (String [] args) { // main method entry point
        ArrayList<Array3> go = new ArrayList<>(); // creating ArrayList to store Array3 objects

        Array3 a1 = new Array3("Ruturaj"); // creating first object
        Array3 a2 = new Array3("Rutu"); // creating second object
        Array3 a3 = new Array3("raj"); // creating third object
        Array3 a4 = new Array3("Rajendra"); // creating fourth object

        System.out.println("This is Printing the Name "); // printing header message


        go.add(a1); // adding a1 into list
        go.add(a2); // adding a2 into list
        go.add(a3); // adding a3 into list
        go.add(a4); // adding a4 into list


        for (Array3  p : go){ // looping through every Array3 object in go
            System.out.println(p.name); // printing name of current object

        }
    }
}

/*
 * Main consept: Storing user-defined objects in an ArrayList.
 * This program creates four Array3 objects with different names and
 * adds all of them into an ArrayList called go.
 * A for-each loop then prints out each object's name field.
 */
