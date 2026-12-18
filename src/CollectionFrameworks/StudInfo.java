package CollectionFrameworks; // package name
import java.util.ArrayList; // importing ArrayList from java.util
public class StudInfo { // class for storing and printing student names
    public void Run () { // helper methd to print intro message
        System.out.println("Lets Create Arraylist "); // printing intro line
    }
        public static void main (String [] args ) { // main method entry point
            ArrayList<String> info = new ArrayList<>(); // making ArrayList to hold student names
            info.add("Ruturaj"); // adding index 0 name
            info.add("Ganesh"); // adding index 1 name
            info.add("Raj"); // adding index 2 name
            info.add("Gnyaaa"); // adding index 3 name
            info.remove(1); // removing element at index 1 ("Ganesh")
            System.out.println(info.size()); // printing updated size of list (3)

            for( String data : info ){ // enhanced for-loop over remaining names
            System.out.println(data);} // printng each student name
        }
    }

/*
 * Main concept: Adding, removing by index, and iterating an ArrayList.
 * This program adds four student names into a String ArrayList,
 * removes the name at index 1, and prints the new size of the list.
 * Finally, it loops through the list to print each remaining name.
 */

