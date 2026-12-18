package CollectionFrameworks; // package name
import NEXT_CHAPTER.Array; // extra import from another package

import java.util.*; // importing java.util classes (including ArrayList)
public class Practice_01 { // helper class with a name field and print methd
    String name; // instance varible name (starts as null)

    public void OP(String name) { // method that prints the passed name
        System.out.println(name); // printing name parameter to console
    }
}

    class done_2 { // class with main method
        public static void main(String[] aegs) { // main method entry point
            ArrayList<String> s1 = new ArrayList<>(); // creating String ArrayList s1

            Practice_01 p1 = new Practice_01(); // creating object of Practice_01

            p1.OP("Rutu"); // calling OP method with "Rutu"
            p1.OP("Raj"); // calling OP method with "Raj"
            p1.OP("Suraj"); // calling OP method with "Suraj"

            s1.add(p1.name); // adding p1.name (which is null since not set) into s1


            for (String p : s1) { // looping over s1 elements
                System.out.println(s1); // printng the ArrayList s1
            }

        }
    }

/*
 * Main concept: Calling methods on an object and using ArrayList.
 * This program creates a Practice_01 object, calls OP() three times to
 * print names, and adds p1.name (which stays null) to an ArrayList.
 * Then a for-each loop prints the contents of the list.
 */
