package DSA; // package name

// class to print a number triangle pattern
public class Num {
    // main method starts the program
    public static void main (String [] args ){
        int n = 10 ; // total number of rows to print
        // outer loop runs from row 1 up to 10
        for (int i = 1; i <= n ; i++){
            // inner loop prints numbers from 1 up to current row i
            for (int j = 1 ; j <= i ; j ++){
                System.out.print(j+""); // printing j on same line
            }
            System.out.println( ); // moving to next line after row finishes
        }
    }

}

/*
 * This file prints a half pyramid number pattern using nested loops.
 * Variable n sets the total rows to 10.
 * Outer lopp controls rows from 1 to n, and inner loop prints 1 to i.
 * After each row finishes println() moves the cursor to a new line.
 */
