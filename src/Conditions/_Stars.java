package Conditions; // package name

public class _Stars { // public class _Stars
    public static void main (String [] args ) { // main method starts here

       for (int i =15 ; i >1; i--){ // outer loop decreasing i from 15 down to 2
           for ( int j =10 ; j >i ;j--){ // inner loop prints stars only when i is under 10
       System.out.print("*"); // prints one star on same line
    }
           System.out.println(" "); // prints space and goes to next line
}}}

/*
 * Summary: This file uses nested for loops to print a star pattern.
 * Outer loop runs i from 15 down to 2, and inner loop checks j > i starting at 10.
 * When i becomes 9 or smaller, the inner lopp starts printing stars,
 * creating more stars on each row as i gets smaller.
 */