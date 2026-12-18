package Conditions; // package name

public class GO1 { // class GO1

    public static void main (String[] args) { // main method starts here

           int a = 10 ; // first integer variable
         int b = 19 ; // second integer variable
         int sum = a+b ; // adding a and b and storing in sum
        do { // do-while loop runs at least one time before checking condition
            System.out.println(sum); // prints sum (29)

        }
        while (sum < 10  ); // condition is false (29 < 10), so lopp stops after first run
    }
}

/*
 * Summary: This file shows how a do-while loop behaves when condition is false.
 * It calculates sum = 10 + 19 which is 29, then enters the do block.
 * Becuase do-while checks the condition at the end, it prints 29 once
 * and then exits since 29 is not less than 10.
 */
