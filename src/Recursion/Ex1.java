package Recursion; // package name for recursion examples

import java.sql.SQLOutput; // extra unused import

public class Ex1 { // class Ex1 starts here
    public static  void Fast (int n) { // recursive method Fast taking integer n
        if (n == 0 ) { // base case: stop when n reaches 0
            System.out.println("Go..!"); // prints Go..! at the end
            return; // stops recursion and goes back
        }
        System.out.println(n); // prints current countdown number

        Fast(n-1 ); // calling Fast again with n-1 till n becomes 0
    }
    public static void main (String [] args ) { // main method starts program
        System.out.println("  lets start countdown "); // printing starting message
        Fast(10); // calling Fast methd starting from 10
    }
}

/*
 * This programe shows a simple countdown using recursion instead of a loop.
 * Method Fast calls itself again and again with n-1 until n hits zero.
 * When n == 0, the base case prints Go..! and returns to stop infinite calls.
 * In main, calling Fast(10) prints numbers from 10 down to 1 then Go..!.
 */
