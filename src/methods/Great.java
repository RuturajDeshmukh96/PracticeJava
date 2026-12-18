package methods; // belongs to methods package

public class Great { // public class named Great
    public static void main(String[] args) { // main method where program begins

        int a = 90; // first number varible
        int b = 40; // second number variable
        int c = 35; // third number variable

        if (a >= b && a >= c) { // checking if a is bigger than or equal to both b and c
            System.out.println(" A is greate"); // prints that A is greatest

        } else if (b >= a && b >= c) { // checking if b is bigger than or equal to both a and c
            System.out.println(" B is greater  "); // prints that B is greatest


        } else if (c >= a && c >= b) { // checking if c is greatest among all three
            System.out.println("C is greater"); // prints that C is greatest
        }

    }
}

/*
 * Summary: This programe finds the largest number among three integers using if / else-if.
 * It uses the logical AND operator (&&) so two comparisons must both be true at once.
 * Here a is 90, which is bigger than b (40) and c (35), so the first block runs.
 * This is a classic beginner problem for compairing three values with conditions.
 */