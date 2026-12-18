package Practice; // Practice package

public class Test2 { // class Test2

    public static void main(String[] args) { // main method starts here

        for (int i = 1; i <= 10; i++) { // outter loop controls number of rows from 1 to 10
            for (int j = 1; j < +i; j++) { // inner loop prints stars less than i on current row
                System.out.print("*"); // printng one star without going to next line
            }

            System.out.println(); // moves cursor to new line after each row finishes
        }
    }
}

/*
 * This program prints a right-angled triangle star pattern using nested for loops.
 * The outer loop i runs 10 times for each row, and the inner loop j prints stars on that row.
 * Notice j < +i stops one step early (for i=1 it prints 0 stars, then 1, 2, up to 9 stars).
 * After the inner loop finishes a row, println() moves down to start the next line.
 */