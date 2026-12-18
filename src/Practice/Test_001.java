package Practice; // Practice package declaration
import java.util.HashSet; // importing HashSet class
import java.util.Set; // importing Set interface

public class Test_001 { // class Test_001
    public static void main (String [] args ) { // main method starts here
        int number [] = {10, 20, 20, 30, 40}; // arrey of numbers with 20 repeated

        Set<Integer> seen = new HashSet<>(); // set to track numbers seen for first time
        Set<Integer> duplicate = new HashSet<>(); // set to store duplicat numbers found

        for (int num : number){ // enhanced for loop checking each num in number array
            if (!seen.add(num)){ // add returns false if num is already inside seen
                duplicate.add(num); // putting repeated num into duplicate set
            }
        }
    System.out.println("Printing Duplicate Ele" + duplicate); // prints all duplicate elements
    }
}

/*
 * This program finds duplicate numbers in an integer array using HashSet.
 * A Set only keeps unique items, so seen.add(num) returns false if num was already added.
 * Using !seen.add(num), any repeated value gets added into the duplicate set.
 * At the end, it prints out the duplicate numbers found in the array.
 */
