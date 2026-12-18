package DSA; // package name
import java.util.Scanner ; // importing Scanner to take user input
// class to read and print elements of a 2D array
public class P1 {
    // main method starts running
    public static void main (String [] args ){
        Scanner sc =  new Scanner(System.in); // making scanner object
        System.out.println("Enter the Row number : "); // asking user for rows
        int row = sc.nextInt(); // reading row count
        System.out.println("Enter the Column number : "); // asking user for columns
        int col = sc.nextInt(); // reading colmn count
        System.out.println("Enter your elements in the Array : "); // prompt for values
         int Arr [] [] = new int[row][col] ; // creating 2D array of size row x col
        // nested loop to fill values into Arr
        for (int i = 0 ; i< row ; i++){ // outer loop for rows
            for (int  j = 0 ; j < col ; j++){ // inner loop for columns
                Arr [i] [j] =  sc.nextInt(); // storing input at position [i][j]
            }
        }
      // nested loop to print each value on a new line
      for (int i = 0 ; i < row ; i ++) {
          for (int j = 0 ;j  < col ; j++){
              System.out.println(Arr[i][j] + " "); // printng element at [i][j]
          }
      }

    }


}

/*
 * This file practices 2D array input and output using Scanner.
 * User enters row and column size first to build the Arr matrix.
 * First nested loop reads all integers from keyboard into Arr[i][j].
 * Second nested loop goes through every cell and prints its value.
 */
