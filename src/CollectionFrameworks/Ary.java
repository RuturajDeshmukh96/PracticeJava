package CollectionFrameworks; // package name
import java.util.*; // importing all classes from java.util (including ArrayList)

public class Ary { // class Ary with one String field
    String name ; // varible to hold name

    public Ary (String name ){ // constructor to assign name
        this.name =name ; // setting object's name from paramter
    }
}

class Ary2 { // driver class with main method
     public static void main(String[] args) { // main method starts here


    ArrayList<Ary> done = new ArrayList<>(); // creating ArrayList to store Ary objects
    Ary a = new Ary("Rutu-raj"); // creating first Ary object
    Ary b = new Ary("Raj-Rutu"); // creating second Ary object

    done.add(a); // adding first object into done list
    done.add(b); // adding second object into done list


      for (Ary p : done){ // loopng over each Ary object in done
          System.out.println(p.name); // printing name of each object
      }
}}

/*
 * Main concept: Storing custom objects in an ArrayList using wildcard import.
 * This program creates two Ary objects, stores them inside an ArrayList
 * named done, and iterates through the list with a for-each loop to
 * print the name field of every object.
 */