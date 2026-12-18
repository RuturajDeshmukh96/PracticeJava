package Conditions; // package name

public class Continue { // public class named Continue
    public static void  main  (String [] args ) { // main method where program starts
        for  (int a = 1 ; a<10 ; a++) { // for lopp running from a=1 up to 9
            if (a==2 ){ // checking if a equals 2
                continue; // skips rest of this loop turn when a is 2
            }
            System.out.println("Lets go..!"); // prints message for all values except 2
            System.out.println(a); // printng current value of a
        }

    }
}

/*
 * Summary: This file explains how the continue keyword works inside a loop.
 * The for loop counts from 1 to 9 using variable a.
 * Whenever a becomes 2, continue skips the print statements for that step,
 * and the loop moves on to the next number.
 */
