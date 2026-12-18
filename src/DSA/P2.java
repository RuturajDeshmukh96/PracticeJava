package DSA; // package name
import scanexample.Sc; // unused import from scanexample package

import java.util.Scanner; // importing Scanner for user input
// class for practicing 2D array input and printing
public class P2 {
    // main method where program begins
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in); // creating scaner object

        System.out.println("Enter Row numbers: "); // asking for rows
        int row = s.nextInt(); // reading number of rows

        System.out.println("Enter column numbers: "); // asking for columns
        int col = s.nextInt(); // reading number of columns

        System.out.println("Enter your array elements : "); // asking for matrix items
        int Array []  [] = new int [row][col]; // creating 2D array with given size


        // nested loop to take input for each row and column
        for (int i = 0 ; i < row ;  i ++){
            for (int j = 0 ; j < col ; j ++){
                Array[i][j] = s.nextInt(); // saving input number into Array[i][j]
            }
        }


        // nested loop to print elemnts (note: outer loop uses col here)
        for (int i = 0 ; i < col ; i++){
            for (int j =0 ; j< col; j++){

                System.out.println(Array[i][j] + " "); // printing element
            }
        }
        System.out.println(" Printing Your Elements :- "); // message printed at the end
    }
}

/*
 * This programe takes a 2D array from user input and prints its values.
 * Scanner reads row and col sizes and builds an int 2D array.
 * First nested loop fills all cells of Array[i][j] from user input.
 * Second nested loop prints the stored numbers and then a closing message.
 */
