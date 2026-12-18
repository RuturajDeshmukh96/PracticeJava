package Conditions ; // package folder name

public class _Do { // public class _Do

    public static void main  (String [] args){ // main method starts here

        int z = 10; // starting integer varible set to 10

        do { // do-while block starts executing before checking condition
            System.out.println(z); // prints current value of z
             z++; // increases z by 1 each round
        }

        while ( z <=110); // keeps repeating loop till z becomes greater than 110
    }
}

/*
 * Summary: This file is a simple do-while loop example printing numbers.
 * Variable z starts at 10, prints its value, and increments by 1.
 * The while condition checks if z <= 110 at the end of each turn,
 * so it prints all numbers from 10 up to 110 cleanly in order.
 */

