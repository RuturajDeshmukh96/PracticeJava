package CollectionFrameworks; // package declaration
import java.util.HashMap; // importing HashMap from java.util
public class Hashmap { // class practicing basic HashMap operations

    public static void main (String [] args ){ // main methd entry point
        HashMap<Integer,String > stud = new HashMap<>(); // making HashMap with Integer keys and String values
        stud.put(1,"aj"); // adding student 1 -> "aj"
        stud.put(2,"bj"); // adding student 2 -> "bj"
        stud.put(3,"cj"); // adding student 3 -> "cj"
        stud.put(4,"dj"); // adding student 4 -> "dj"
        stud.get(2); // fetching value for key 2 (not saved or printed here)
        stud.remove(4); // removing entry with key 4 from the map
        System.out.println("This  is the printing the stud hashmap \n" + stud ); // printng the entire HashMap

    }
}

/*
 * Main consept: Basic HashMap methods (put, get, remove, print).
 * This program adds four Integer-to-String pairs into a HashMap called stud,
 * calls get(2), removes key 4 using remove(4), and prints the remaining
 * key-value pairs directly to the console.
 */
