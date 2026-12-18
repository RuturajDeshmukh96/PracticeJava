package Conditions; // package declaration
import java.io .*; // importing java.io package classes


public class Great { // public class Great
    public static void main (String [ ] args) { // main method starts here
        int a = 93; // storing first number in a
        int b = 34; // storing second number in b
        int c = 95; // storing third number in c


        if (a >= b && a >= c) { // checking if a is bigger than or equal to both b and c
            System.out.println(" A is the greater number "); // prints if a is greatest

        }else if (b >= a && b >= c) { // checking if b is greater than or equal to a and c
            System.out.println("B is  greater number "); // prints if b is greatest

        } else if (c >= a && c >= b) { // checking if c is greater than or equal to a and b
                System.out.println("c is greater number "); // prints if c is greatest


            }

    }
}

/*
 * Summary: This program finds the largest among three numbers a, b, and c.
 * It uses if and else-if statments with the && (AND) operator
 * to compare each varible against the other two.
 * Whichever condition is true prints the greatest number.
 */
