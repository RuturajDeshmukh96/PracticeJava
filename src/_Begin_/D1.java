package _Begin_; // package name for beginner programs

public class D1 { // class D1 for basic loop addition
    static void main() { // main method entry point
        int x = 0; // varible x starts at 0 to hold total sum
        for (int i = 0 ; i <= 10 ; i ++){ // lopp runs from 0 up to 10
            x = x + i ; // adding i to x on every loop turn
        }
        System.out.println(x); // printing final sum value after loop ends

    }
}

/*
 * Main concept: Basic for-loop and accumulation variable.
 * This program adds all numbers from 0 to 10 into a variable x
 * and then prints the final total (55) at the end.
 * Good quick practice for how a for loop updates a sum.
 */
