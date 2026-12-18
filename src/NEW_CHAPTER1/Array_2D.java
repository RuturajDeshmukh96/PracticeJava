package NEW_CHAPTER1; // package where this file is kept

public class Array_2D { // class to practice 2D arrays
    public static void main (String [] args ){ // main methd starts the program
        System.out.println("This is Printing 2D Array"); // prints heading message
        int [] [] flats ; // declaring a 2D int array (rows and columns)
        flats = new int [2] [3]; // creating 2 rows and 3 columns in memory
        flats [0] [0] = 001; // putting value in row 0, col 0
        flats  [0] [1] = 002; // row 0, col 1
        flats  [0] [2] = 003; // row 0, col 2
        flats [1] [0] = 101; // row 1, col 0
        flats  [1] [1] = 102; // row 1, col 1
        flats  [1] [2]= 103; // row 1, col 2
        for (int [ ] row : flats ){ // outer loop picks each row arrey
            for (int  element : row ){ // inner loop picks each number in that row
                System.out.print(element+ "  "); // printing number with space on same line
            }
            System.out.println(); // moving to next line after finishing one row
        }
    }
}

/*
This file covers creating and printing a 2D array in Java.
First we declare a 2 by 3 array called flats and fill each box manually.
Then nested for-each loops go row by row to print all values like a table.
Good example for understanding rows and columns in 2D arrays.
*/
