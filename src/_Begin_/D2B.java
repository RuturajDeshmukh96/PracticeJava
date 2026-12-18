package _Begin_; // package name

public class D2B { // class to print odd numbers above 50
    static void main() { // main method
        for (int i = 0; i <= 100; i++) { // looping i from 0 to 100
            if (i % 2 != 0) { // cheking if i is odd using modulus operator
                if (i > 50) { // nested if statment checking if i is greater than 50
                    System.out.println(i); // printing i when both conditions pass
                }
            }
        }
    }
}

/*
 * Main concept: Nested if conditions inside a for loop.
 * This program checks numbers from 0 to 100 and filters out
 * only the odd numbers that are also greater than 50.
 * Matching numbers are printed one by one on new lines.
 */