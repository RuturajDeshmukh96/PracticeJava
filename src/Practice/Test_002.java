package Practice; // Practice package
import java.util.HashSet; // importing HashSet for fast unique storage
import java.util.Set; // importing Set interface
public class Test_002 { // class Test_002
public static void main (String [] arg ){ // main method starts program

    int number [] = {1,2,2,3,3,4,4,5,7,88,77,66}; // array with multiple repeated numbers

    Set<Integer> seen = new HashSet<>(); // set holding unique numbers encountered so far
    Set<Integer> dupli = new HashSet<>(); // set holding repeated numbers

    for (int num : number ){ // for-each lopp going through every element in number
        if (!seen.add(num)){ // checking if num could not be added becuase it already exists
            dupli.add(num); // saving duplicate number into dupli set
        }
    }
    System.out.println(dupli); // printing the set of duplicate numbers
}
}

/*
 * This file practices finding all duplicate integers in an array with HashSet.
 * We loop over each item in number and try adding it to the seen set.
 * Whenever seen.add(num) returns false, we know that number appeared before so we add it to dupli.
 * Finally it prints dupli, which shows each repeated number once.
 */
