package NEW_CHAPTER1; // package name for this chapter

public class Array_2D1 { // class for 2D array with normal for loop

    public static void main(String[] args) { // main method starts here

        int[][] flats; // declaring 2D integer array
        flats = new int[2][3]; // making space for 2 rows and 3 cols

        flats[0][0] = 11; // setting first row values
        flats[0][1] = 22;
        flats[0][2] = 33;

        flats[1][0] = 100; // setting second row values
        flats[1][1] = 102;
        flats[1][2] = 103;

//        for (int i = 0; i < flats.length; i++) {
//            for (int j = 0; j< flats[i].length ; j++) {
//                System.out.println(flats[i][j]);
//            }
//        }
//    }
//}
  for (int i = 0 ; i<flats[i].length;i++){ // outer lopp for row index i
     for (int j = 0; j <flats[i].length;j++){ // inner loop for column index j
System.out.println("Printing Array using the for each loop"); // prints label text
          System.out.println(flats[i][j]); // printng element at row i and col j

          }
      }}
  }

/*
This program sets up a 2 by 3 2D array and tries printing it with index loops.
It assigns numbers to each row and column position one by one.
Then nested for loops use index variables i and j to access each cell.
Useful practice for seeing how 2D array indexing works in Java.
*/
