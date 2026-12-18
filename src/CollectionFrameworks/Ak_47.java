package CollectionFrameworks; // package declaration
import java.util.ArrayList; // importing ArrayList class


public class Ak_47 { // class Ak_47 with a name property
    String name; // varible to store name
    public Ak_47 (String name ){ // construcor that sets name and prints message
        this.name = name; // saving passed name into this object
        System.out.println("Arrays"); // prints Arrays whenever object is made
    }
}

class Run { // driver class with main method

  public static void main(String[] args) { // main method entry point

        ArrayList<Ak_47> go = new ArrayList<>(); // creating an ArrayList for Ak_47 objects
        Ak_47 a = new Ak_47("rutu"); // creating first Ak_47 objct
        Ak_47 a2 = new Ak_47("raj"); // creating second Ak_47 object

        go.add(a); // adding a into the list
        go.add(a2); // adding a2 into the list

        for (Ak_47 d  : go){ // looping over every Ak_47 object in go
            System.out.println(d.name); // printing each object's name
        }
    }
}

/*
 * Main concept: Using ArrayList with custom objects and constructors.
 * Each Ak_47 object sets its name and prints "Arrays" when created.
 * In the Run class, two objects are added to an ArrayList and their
 * names are printed one by one using a for-each loop.
 */