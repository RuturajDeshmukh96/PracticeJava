package Practice; // package declaration

public class L4 { // class L4 starts here
    public static void main(String[] args) { // main method starts program
        // loop goes from 0 up to 100
        for (int i = 0; i <= 100; i++) {
            // outer if only lets numbers bigger than 5 pass
            if (i > 5) {
                // nestd if checks if numbr is odd
                if (i % 2 != 0) {
                    System.out.println(i + " " + "Odd"); // prints odd number
                } else { // goes here if not odd
                    // another check for even number
                    if (i %  2 == 0) {
                        System.out.println(i + " " + "Even"); // prints even number
                    }
                }
            }
        }
    }
}
/*
 * This file practices nestd if statements inside a for loop from 0 to 100.
 * First it skips 0 to 5 using if (i > 5), so only numbers 6 to 100 are checked.
 * Inside that, it checks if the numbr is odd using % 2 != 0, otherwise checks % 2 == 0.
 * Each qualifying number gets printed along with Odd or Even.
 */