package CollectionFrameworks; // package declaration
import NEXT_CHAPTER.Array; // unused import from NEXT_CHAPTER package

import java.util.ArrayList; // importing ArrayList class
public class Pract_ArrayList { // class to practice simple ArrayList
    public void start() { // instance methd to print a starting line
        System.out.println("lets start to print the arrayList"); // printing message
    }


    public static void main(String[] args) { // main method starts here
        ArrayList<String> done = new ArrayList<>(); // creating String ArrayList named done

    done.add("go"); // adding "go" into done list
    done.add("One"); // adding "One" into done list
    for (String p : done  ){ // looping for each item in done
        System.out.println(done); // printng the whole done ArrayList on each loop turn
    }
}
}

/*
 * Main consept: Creating an ArrayList and looping through it.
 * This program defines a small ArrayList of Strings, adds two words
 * ("go" and "One") to it, and runs a for-each loop over the elements.
 * Inside the loop, it prints the ArrayList contents.
 */