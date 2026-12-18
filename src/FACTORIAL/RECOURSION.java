package FACTORIAL; // package name

public class RECOURSION { // class practicing recursion for factorial
    public static void main (String [] gnya ){ // main method starts here

        System.out.println(factorial(6)); // calling factorial method with 6 and printing result
    }

    public static int factorial(int n ) { // recursive method taking integer n

        if (n == 1) { // base condition: stop when n reaches 1
            return 1; // retun 1 to stop calling again
        }
            return n * factorial(n-1 ); // methd calls itself with n-1 and multiplies by n

        }

}

/*
 * Study Note Summary:
 * This program teaches the consept of recursion by calculating factorial of 6.
 * Instead of a loop, the factorial method keeps calling itself with n - 1.
 * When n becomes 1, it returns 1 and multiplies all numbers back up to 720.
 */
