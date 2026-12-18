package Conditions; // package name

public class Why { // public class Why
    public static void main (String [ ] args  ) { // main method starts here
        int i = 1; // counter variable starting at 1

        while (i <=100) { // while loop set to run up to 100
            System.out.println(i); // prints current value of i



            if ( i == 50 ){ // checks if i equals 50
                break; // exits while loop immediately at 50
            }
            i++; // adds 1 to i before next turn

        }
    }
    }

/*
 * Summary: This program uses break inside a while loop to stop halfway.
 * The loop condition allows i to go from 1 to 100.
 * However, when i reaches 50, the if statment runs break,
 * stopping the lopp right after printing 50.
 */