package FACTORIAL; // package folder name
import java.util.Scanner ; // importing Scanner class for input
public class ReFact { // class combining Scanner and recursion
    public static void main(String []   args ) { // main method starts here
        Scanner Scan = new Scanner(System.in); // creating Scanner object
        System.out.println("enter the number which u want to check factorial :"); // asking user for number

        int n = Scan.nextInt(); // reading integer input into n
  System.out.println(factorial(n)); // calling factorial(n) and printing answer
    }
    public static int factorial( int n ){ // recursive method for calulating factorial

        if (n == 1 ) { // base case to stop recursion at 1
            return 1; // returns 1 when n is 1
        }
            return n* factorial(n-1); // recursive call with n-1
        }
    }

/*
 * Study Note Summary:
 * This file combines user input (Scanner) with a recursive factorial method.
 * It reads an integer n from the user and passes it to factorial(n).
 * The method exicutes recursively until n reaches 1 and prints the final answer.
 */


