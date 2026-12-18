package Conditions; // package name

public class Try { // public class Try


    public static void main (String [] args) { // main method starts here

        for (int a = 1 ; a <=10 ; a++){ // for loop running from 1 to 10
            System.out.println(a); // prints current number a

            System.out.println("Stay Consistant "); // prints motivation line each turn

            if (a == 8){ // checking if a reached 8

                System.out.println("Don,t stop "); // prints special message at 8
                break ; // stops the lopp early when a is 8
            }
        }
    }
}

/*
 * Summary: This file explains how the break keyword stops a for loop early.
 * Normally the loop counts from 1 up to 10 and prints each step.
 * When a hits 8, the if condition triggers and break exits the loop,
 * so numbers 9 and 10 never get printed becuase loop stopped.
 */
