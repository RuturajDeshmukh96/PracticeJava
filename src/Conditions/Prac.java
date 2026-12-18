package Conditions; // package name
import  java .util.*; // importing utility package for Scanner
public class Prac { // public class Prac
    public static void main(String[] args) { // main method starts here

        System.out.println("enter your age") ; // asking user to type their age
        Scanner scan = new Scanner(System.in); // creating Scanner object to take input
        int age = scan.nextInt(); // reading integer age from keyboard

        switch (age) { // switch block matching exact age values

            case 18: // runs if age is 18
                System.out.println("you are able to vote in india "); // prints voting message
                break; // stops switch from checking further cases

            case 21: // runs if age is 21
                System.out.println(" you are mature now"); // prints mature message
                break; // exits switch block

            case 30: // runs if age is 30
                System.out.println(" you are senior citizens now"); // prints age 30 message
                break; // exits switch block

            case 50: // runs if age is 50
                System.out.println(" you are  at the age of retirement  now "); // prints retirement message
                break; // exits switch block
            default: // runs if age does not match 18, 21, 30, or 50
                System.out.println(" just live healthy life "); // prints defult message
            }

        }
    }

/*
 * Summary: This programe uses a switch-case block to check specific ages.
 * User enters their age using Scanner and switch matches it against cases.
 * Break statements stop fall-through after a matching case runs,
 * and default prints a general message for all other ages.
 */
