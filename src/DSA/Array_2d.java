package DSA; // package name
// importing Arrays and Scanner
import java.util.Arrays;
import java.util.Scanner;
// class to read and print a 2D array without prompt messages
public class Array_2d {
    // main method where code begins
    public static void main(String [ ] args ){
        Scanner s = new Scanner(System.in); // creating scaner object
        int rows = s.nextInt(); // reading number of rows
        int col = s.nextInt(); // reading number of columns
        int Twod [] [] = new int [rows] [col] ; // making 2D array of size rows x col

        // loop to read input values into 2D array
        for (int i = 0 ; i < rows ; i ++ ){ // outer loop for rows
            for (int j = 0 ; j < col; j ++){ // inner loop for columns
                Twod [i] [ j] = s.nextInt(); // storing each integer
            }
        }
        // loop to print stored values row by row
        for (int i =0 ; i < rows ; i++){
            for (int j = 0 ; j< col; j++){
                System.out.print(Twod [i] [ j] + " "); // printing element with space
            }
            System.out.println(); // moving to next line for next row
        }
    }







}

/*
 * This programe takes a 2D matrix from user input and prints it back.
 * First two inputs set row and column counts for the Twod arrey.
 * First nested loop fills every cell [i][j] using Scanner.
 * Second nested loop prints all elements in proper row and column order.
 */
