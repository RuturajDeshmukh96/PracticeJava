package CollectionFrameworks; // package name
import java.util.ArrayList; // importing ArrayList to store shopping items
public class Amazon { // class simulating a simple shopping cart list
    public static void main(String[] args) { // main method starts here
        ArrayList<String> shopping = new ArrayList<>(); // making ArrayList of String items
        shopping.add("ihone"); // adding first phone name to list
        shopping.add("redmi"); // adding second phone name
        shopping.add("samsung"); // adding third phone name
        shopping.add("nokia"); // adding fourth phone name

        shopping.remove("nokia"); // removing nokia from the shopping list
        System.out.println(shopping.size()); // printng how many items are left in list
        System.out.println("you ordered devices "); // printing heading message
        for (String a : shopping){ // for-each lopp to go through remaining devices
            System.out.println(a); // printing each ordered device name
        }

    }
}

/*
 * Main concept: Basic ArrayList operations (add, remove, size, loop).
 * This program creates a String ArrayList of phone names, removes one
 * item ("nokia"), and displays the updated list size.
 * Then it loops over the list and prints all remaining items.
 */