public class Test { // class for star pattern practice
    public static void main(String [] args ){ // main method starts the programe

        // outer loop controls how many rows get printed (from 25 down to 11)
        for (int i = 25 ; i > 10 ; i--){
            // inner loop prints stars in each row while j is greater than i
            for (int j = 35 ;  j > i ; j--){

                System.out.print("*"); // printng one star without moving to next line

            }
            System.out.println(); // moving cursor to a new line after each row finishes
        }
    }
}

/*
 * Summary: This program prints a growing star triangle pattern using nested for loops.
 * The outer loop runs i backwards from 25 down to 11 to control each row.
 * The inner loop runs j from 35 down until j > i, printing more stars on every new row.
 * After the inner loop ends, println() moves to the next line for the next row.
 */
