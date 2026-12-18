package Conditions; // package name
import java.util.*; // importing Scanner class
public class _Odd { // public class _Odd
  public static void main (String [ ] args ) { // main method starts here
      Scanner scan = new Scanner (System.in); // creating Scanner object scan
      System.out.println("enter the start number:"); // prints prompt message
      //int a = scan.nextInt();
       int a = 3; // fixed limit variable a set to 3
      for ( int  i = 0 ; i<= a; i++ ){ // for loop running i from 0 to 3
          System.out.println(2*i+1); // formula 2*i+1 gives odd numbers (1, 3, 5, 7)
      }

  }

}

/*
 * Summary: This programe prints odd numbers using a simple math formula in a for loop.
 * Variable a is set to 3, and i runs from 0 up to 3.
 * Inside the lopp, 2*i+1 calculates each odd number and prints it,
 * giving 1, 3, 5, and 7 on the screen.
 */

