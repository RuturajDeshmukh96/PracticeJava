package Conditions; // package declaration
import java .util.*; // importing Scanner class from util package
public class Raw { // public class Raw

 public static void main (String [] args ) { // main method starts here

     Scanner run = new Scanner (System.in); // creating Scanner object named run
     System.out.println("Enter your age here "); // asking user to type age
    // int age ;
     int age = run.nextInt(); // reading integer age from user

     if (age >= 50 ){ // checking if age is 50 or above
         System.out.println("You are experinced"); // prints experienced message
     } else if (age >= 40 ){ // checking if age is between 40 and 49
         System.out.println("You are semi - experinced "); // prints semi-experienced message
     } else if ( age >= 30  ){ // checking if age is between 30 and 39
         System .out.println("You are well matured"); // prints matured message
     } else if (age >=  20  ){ // checking if age is between 20 and 29
         System.out.println(" You are young A hot Blodded"); // prints young message
     } else // runs if age is below 20
         System.out.println ("You are baby "); // prints baby message
     }


 }

/*
 * Summary: This program uses an if-else-if ladder to group age ranges.
 * It takes age from user via Scanner and checks conditions from top to bottom.
 * First true condition prints the matching experience level,
 * and final else handles anyone below 20 becuase none above matched.
 */

