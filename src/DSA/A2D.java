package DSA; // package name
import java.util.*; // importing Scanner and other utility classes
// class to take 2D array input and print it as a matrix
public class A2D {
    // main method where programe starts
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in); // creating scanner to take input
        System.out.println("enter the row number : "); // asking user for row count
        int rows = sc.nextInt(); // reading number of rows
        System.out.println("enter the column number :"); // asking user for column count
        int col = sc.nextInt(); // reading number of columns
        System.out.println("enter elements in your defined matrix "); // asking for matrix numbers
        int Ar2 [] [] = new int[rows][col]; // creating 2D arrey of size rows x col

       // nested loop to fill values inside 2D array
       for (int i = 0 ; i< rows ; i ++) { // outer loop for each row
           for (int j = 0; j < col; j++) { // inner loop for each column in that row
               Ar2[i][j] = sc.nextInt(); // storing user number at [i][j]
           }
       }
           // nested loop to print the 2D array in grid form
           for (int i = 0 ; i < rows; i ++) { 
               for (int j = 0 ; j < col; j++ ){
                   System.out.print(Ar2 [i] [j] + " "); // printing element with a space
               }
               System.out.println(); // moving to next line after each row
           }
       }

}

/*
 * This file shows how to make and print a 2D array (matrx) in java.
 * First it takes row and column sizes from the user using Scanner.
 * Then a nested for loop reads all numbers into Ar2[i][j].
 * Another nested loop prints the matrix row by row on the screen.
 */
