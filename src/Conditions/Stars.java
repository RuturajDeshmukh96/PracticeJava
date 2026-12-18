public class Stars { // public class Stars (no package line here)
    public static void main(String [] args) { // main method starts here

//        int n = 10;

        for(int i = 5; i >= 1; i--) { // outer lopp controlling number of rows

            for(int j = 5; j >= i; j--) { // inner loop controlling stars printed per row
                System.out.print("*"); // prints star without moving to new line
            }

            System.out.println(); // moves cursor to next line after finishing a row
        }
    }
}

/*
 * Summary: This file prints a growing triangle pattern of stars using nested loops.
 * Outer loop runs i from 5 down to 1 for the 5 rows.
 * Inner loop prints stars from 5 down to i, so each row gets one more star,
 * and println() breaks the line after each row finishes printng.
 */