package DSA; // package name

// class to print an inverted (upside down) star triangle
public class St1 {

    // main method starts execution
    public static void main (String [] args ){
        int n = 5 ; // starting row size
        // out loop
        // outer loop counts down from n to 0
        for (int i = n ; i >= 0; i--){
            // inner loop
            // prints stars from 0 up to current value of i
            for (int j = 0 ; j<=i ; j++){
                System.out.print("*"); // printing one star
            }
            System.out.println("  "); // going to next line after row finishes
        }
    }
}

/*
 * This programe prints an upside down star triangle using nested loops.
 * Outer loop starts at 5 and goes down to 0 by doing i--.
 * Inner loop prints i+1 stars on each line so stars get fewer each row.
 * println() moves to the next line once a row of stars is done.
 */
