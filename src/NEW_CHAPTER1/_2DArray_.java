package NEW_CHAPTER1; // package name
import java .util.Arrays ; // importing Arrays class so we can print 2D arrays easily
public class _2DArray_ { // class starts here
    public static void main (String [] args ){ // main method where code begins
        int [] [] mat1 = {{1,2,3}, // creating first 2D matrix directly with values
                          {4,5,6 }}; // second row of mat1
        int [] [] mat2 = {{9,8,7}, // creating second 2D matrix
                           {6,5,4}}; // second row of mat2
        System.out.println("printing the array 1" ); // simple print statment for mat1
        System.out.println(Arrays.deepToString(mat1) ); // using deepToString to print whole 2D array in one line
        System.out.println("  printing the array 2"); // label for second array
        System.out.println(Arrays.deepToString(mat2)); // printing mat2 easily without writing loops

    }
}

/*
This programe shows a quick shortcut to print 2D arrays in Java.
Instead of writing nested loops, it imports java.util.Arrays and calls deepToString.
Two small 2x3 integer matrices mat1 and mat2 are created and printed right away.
Handy trick when you just want to check what is inside a 2D array.
*/
