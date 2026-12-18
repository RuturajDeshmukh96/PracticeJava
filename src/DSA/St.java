package DSA; // package declaration

// class to print a growing star triangle pattern
public class St {
  // main method where programe starts
  public   static void main(String[] args) {
        int a = 100; // max row limit (prints 101 rows)


        // outer loop controls each row from 0 to 100
        for  (int i = 0 ; i <= a; i ++ ){
         // inner loop prints i+1 stars on current row
         for   (int j = 0 ; j <= i ; j ++){
                System.out.print("*"); // printing one star without new line
            }
            System.out.println("  "); // moving to next line after row ends
        }
        }

    }

/*
 * This file uses nested for loops to print a right-angle star pattern.
 * Outer loop runs from 0 up to 100, making 101 rows in total.
 * Inner lopp prints stars from 0 to i, so each new row has one more star.
 * println() after the inner loop jumps to the next line for the next row.
 */

