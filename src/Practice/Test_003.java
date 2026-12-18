package Practice; // package name
import javax.swing.*; // imported swing package (unused here)
import java.util.HashSet; // importing HashSet class
import java.util.Set; // importing Set interface
import java.util.Arrays; // imported Arrays utility (unused here)
public class Test_003 { // class Test_003
    public static void main(String[] agr) { // main method starts execution

        int arr[] = {12, 12, 20,20,12}; // array where 12 appears 3 times and 20 appears 2 times

        Set<Integer> seen = new HashSet<>(); // stores uniuqe values seen in the loop
        Set<Integer> dupli = new HashSet<>(); // stores values that showed up more than once

        for (int num : arr) { // looping through each number in arr
            if (!seen.add(num)) { // if num is already in seen, add returns false
                dupli.add(num); // adding duplicate number to dupli (Set avoids repeating 12 twice)
            }
        }
        System.out.println(dupli); // prints [20, 12] or [12, 20] without extra repeats
    }
}

/*
 * This program uses the same HashSet consept to catch duplicates even when an item repeats 3 times.
 * Even though 12 appears three times in arr, putting it in dupli keeps only one copy of 12.
 * That happens because Set automatically ignores adding an element that is already inside it.
 * So the output prints each duplicate number cleanly only once.
 */