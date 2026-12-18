package DSA; // package name
import java.util.Arrays; // importing Arrays class (not used yet)
// class showing basic 1D array creation and loop printing
public class Array {
    // main method where execution starts
    public static void main(String [] args ) {
        int [] marks = new int  [5]; // making integer arrey of size 5 (index 0 to 4)

        // storing value 23 at every index one by one
        marks [0] = 23;
         marks [1] = 23;
         marks [2] = 23;
         marks [3] = 23;
         marks [4] = 23;

        // lopp runs from index 0 to 4 to print all elements
        for (int i = 0 ; i < 5 ; i ++){
            System.out.println(marks[i]); // printing element at index i
        }


    }
}

/*
 * This simple programe introduces 1D arrays in java.
 * It makes an int array named marks that can hold 5 numbers.
 * Values are placed at index 0 through 4 manually.
 * A for loop visits each index and prints all 5 marks.
 */
