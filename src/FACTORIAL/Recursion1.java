package FACTORIAL; // package name

public  class Recursion1 { // class showing factorial with recursion
    public static void main (String [] RUTU){ // main method starts execution
        System.out.println(factorial(15)); // calling factorial for 15 and printing output


    }
    public static  int factorial(int n ){ // static method taking int paramter n

        if (n == 1 ) { // base case: if n is 1, stop recursing
            return 1 ; // returning 1 when n equals 1
        }
        return n * factorial(n-1); // calling same method with n-1 and multiplying
    }
}

/*
 * Study Note Summary:
 * This programe calculates the factorial of 15 using recursion.
 * When n equals 1 it returns 1, otherwise it returns n * factorial(n - 1).
 * Note: factorial of 15 is very big, so int may overflow here becuase int has a limit.
 */

