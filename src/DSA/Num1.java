package DSA; // package name

// class to print continuously increasing numbers in a triangle
public class Num1 {
    // main method where programe starts
    public static void main(String[] args) {
        int n = 5; // controls how many rows are printed
        int number = 1; // starting counter variable
        // outer loop runs from i = 0 to 5 (6 rows)
        for (int i = 0; i <= n; i++) {
            // inner loop prints i+1 numbers in the row
            for (int j = 0; j <= i; j++) {
                number++; // increasing number by 1 before printing
                System.out.print(number + " "); // printing number with space
            }
            System.out.println(""); // moving to next line after each row
        }
    }
}

/*
 * This programe prints a triangle of increasing numbers (like Floyd's triangle).
 * Outer loop picks the row and inner lopp decides how many numbers to print.
 * Variable number keeps going up by 1 each time without resetting per row.
 * It starts printing from 2 because number++ runs before print().
 */
