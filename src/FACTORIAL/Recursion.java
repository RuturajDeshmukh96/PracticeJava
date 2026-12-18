package FACTORIAL; // package declaration

public class Recursion { // class for factorial using recursion
    public static void main(String[] args) { // main method starts program
        System.out.println(factorial(10)); // calling factorial(10) and printing answer
    }
        // recursive method that multiplies n by factorial of n-1
        public static int factorial ( int n ){

        // checking base case so method doesn't run forever
        if (n == 1 ){
            return 1 ;// this stops the recursion
        }

            return  n* factorial (n- 1); // this calls methods itself for calculations

        }
    }

/*
 * Study Note Summary:
 * This file finds the factorial of 10 using a recursive methd.
 * The method keeps calling itself with n - 1 until n becomes 1 (base case).
 * Once it hits 1, all the pending multiplications finish and print the result.
 */
