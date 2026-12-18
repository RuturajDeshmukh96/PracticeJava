package CollectionFrameworks; // package name for collection practice files
import java.sql.SQLOutput; // extra import (unused here)
import java.util.ArrayList; // importing ArrayList from java.util package
public class A1 { // class A1 representing an item with a name
    String name ; // instance varible to store name
    public A1 (String name ){ // constructor to set name when object is created
        this.name = name ; // assigning paramter name to this object's name
    }
}
class A2 { // second class containing main method
    public static void main(String[] args) { // main method starts here


        ArrayList<A1> Go = new ArrayList<>(); // creating ArrayList that holds A1 objects
        A1 a = new A1("Ruturaj"); // creating first A1 object
        A1 a2 = new A1("Rajratna"); // creating second A1 object
        A1 a3 = new A1("RutuRaj"); // creating third A1 object

        Go.add(a); // adding first object to ArrayList
        Go.add(a2); // adding second object to ArrayList
        Go.add(a3); // adding third object to ArrayList
       // Go.add("Rohit");

        for (A1 d : Go) { // enhanced for-loop going through each A1 object in Go
            System.out.println(d.name); // printing the name field of each object
        }
    }
}

/*
 * Main concept: Storing custom class objects inside an ArrayList.
 * This program defines class A1 with a name field and constructor, then
 * creates three A1 objects and puts them into an ArrayList<A1>.
 * Finally, a for-each loop prints the name of every object in the list.
 */