package _Begin_; // package name

public class D1a { // class to practice factorial calculation
    static void main() { // main methd where code starts


        int fact = 1; // starting fact with 1 becuase multiplying by 0 gives 0

        for (int i = 1; i <= 5; i++) { // loop goes from 1 to 5

            fact = fact * i  ; // multiplying fact by current i each time
            System.out.println(i); // printing current loop number i
        }
    }
}

/*
 * Main concept: Using a for loop for factorial multiplication.
 * This program calculates the factorial of 5 step by step
 * inside the fact variable while looping from 1 to 5.
 * In each iteration, it also prints the current value of i.
 */