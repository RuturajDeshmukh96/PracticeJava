package Conditions; // package name

public class Factorial { // class Factorial
    public static void main(String [] args ){ // main method starts here

        int i = 1; // counter variable starting from 1
        int n = 10; // target number whose factorial we are calulating
          int factorial = 1 ; // variable to hold running product
        while  (i<=n ){ // while loop runs till i reaches n
            factorial *= i ; // multiplies factorial by i and saves back
            i++; // increases i by 1 each round
            System.out.println("Factorial of "  + n +  "is :" +  factorial); // prints current factorial value

        }
    }
}

/*
 * Summary: This programe finds the factorial using a while loop.
 * Starting with i=1 and factorial=1, the loop runs while i <= 10.
 * In each turn it multiplies factorial by i, increments i,
 * and prints the running result step by step.
 */
