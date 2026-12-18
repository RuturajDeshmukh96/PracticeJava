package CollectionFrameworks; // package declaration
import java .util.ArrayList; // importing ArrayList class
public class Array_List { // helper class with a static method
    public static void start() { // static methd so we can call it without making an object
        System.out.println("The Arraylist begin "); // printing starting message
    }
}
class CricketTeam { // class containing main method
    public static void main(String[] args) { // main method entry point
        ArrayList<String> players = new ArrayList<>(); // creating String ArrayList named players
        Array_List.start(); // calling static start() method directly using class name
        players.add("One"); // adding first item at index 0
        players.add("Two"); // adding second item at index 1
        players.add("Three"); // adding third item at index 2
        players.add("Four"); // adding fourth item at index 3
        players.add("Five"); // adding fifth item at index 4
        System.out.println(players); // printing full list at once
        players.remove(1); // removing element at index 1 ("Two")
        System.out.println(players.size()); // printing new size after removal
         for (String p : players ){ // for-each lopp going through remaining items
             System.out.println(p); // printing each item on its own line
         }
    }
}

/*
 * Main concept: Static method call and basic ArrayList manipulation.
 * This program calls a static start() method, fills an ArrayList with
 * five strings, prints the list, removes the item at index 1, prints
 * the updated size, and loops through the remaining elements.
 */