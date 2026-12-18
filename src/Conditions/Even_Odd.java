package Conditions; // package name
import java.util.Scanner; // importing Scanner class for reading input
public class Even_Odd { // class Even_Odd

    public static void main (String [] args ){ // main method starts running here
    Scanner Scan = new Scanner (System.in); // creating Scanner object named Scan
    System.out.println("Enter the number "); // asking user to enter a number

    int num  = Scan.nextInt(); // reading integer input into num varible


     if (num % 2 == 0){ // checking if remainder after dividing by 2 is 0
    System.out.println("the number is even"); // prints even if divisible by 2
    }else { // runs when remainder is not 0
        System.out.println(" the number is odd "); // prints odd mesage

}}}

/*
 * Summary: This program checks whether a user-entered number is even or odd.
 * It reads an integer using Scanner and divides it by 2 using % operator.
 * If remainder equals 0, it prints even; otherwise it prints odd.
 * Simple if-else condition makes the decision here.
 */