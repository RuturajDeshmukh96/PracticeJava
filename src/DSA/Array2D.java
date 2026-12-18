    package DSA; // package name
    import java.util.*; // importing util classes including Scanner
    // class to take 2D array input and display it
    public class Array2D {

        // main method (note: missing public here in original code)
        static void main(String[] args) {
      Scanner sc = new Scanner(System.in); // scanner object for keyboard input
            System.out.println("enter rows number"); // asking for row count
      int rows = sc.nextInt(); // reading rows
            System.out.println("enter column number"); // asking for column count
      int colms = sc.nextInt(); // reading columns

      // creating 2D array with user given rows and columns
      int TwoD [] [] = new int [rows] [colms];
         //row
            // telling user total elements needed (rows * colms)
            System.out.println("enter rows ele " + (rows* colms) + " enter colmn ele");
      // outer loop goes through each row
      for (int i = 0 ; i <rows;i++){
          //column
          // inner loop goes through each colmn in row i
          for (int j = 0 ; j < colms;j++){
       TwoD [i] [j] = sc.nextInt(); // saving user input into cell [i][j]
          }

      }
      //output
            // nested loop to print full 2D array
            for (int i = 0 ; i <rows;i++) {
                for (int j = 0 ; j<colms;j++){
                    System.out.print(TwoD[i][j]+ " "); // printing element and space
                }
                System.out.println(); // newline after one row completes
            }
        }
    }

/*
 * This file practices reading and printng a 2D array using Scanner.
 * User enters row and column size, and then enters rows * colms numbers.
 * First nested loop fills the TwoD arrey row by row.
 * Second nested loop prints all rows and columns in table format.
 */
