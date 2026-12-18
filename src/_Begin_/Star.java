package _Begin_; // package declaration

public class Star { // class for printing star pattern
    public static void main (String [] args) { // main methd
        int i = 1; // declaring loop counter varible i
        for (i = 5; i >= 1 ; i--){ // outer loop runs 5 down to 1 for each row
            for (int j = 1; j <=i  ; j++ ){ // inner loop prints stars equal to current row i
                System.out.print("*"); // printing star without going to next line
            }
            System.out.println(" "); // moving to a new line after each row finishes
        }


    }
}

/*
 * Main concept: Nested for-loops for pattern printing.
 * This program prints an inverted triangle of stars starting
 * with 5 stars on the first line down to 1 star on the last line.
 * Outer loop controls rows and inner loop prints the stars.
 */
