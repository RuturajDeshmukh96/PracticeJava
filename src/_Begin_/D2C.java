    package _Begin_; // package name

    public class D2C { // class for printing odd numbers > 50 using &&
        static void main() { // main method
            for (int i = 0; i <= 100; i++) { // lopp runs from 0 to 100
                if (i % 2 != 0 &&  i > 50) { // checking odd and greater than 50 together with &&


            System.out.println(i); // printng number if both checks are true
        }
    }}}

/*
 * Main concept: Logical AND (&&) operator inside a loop.
 * Instead of nested if blocks, this program combines both checks
 * (number must be odd and greater than 50) into one condition
 * and prints every matching value between 0 and 100.
 */