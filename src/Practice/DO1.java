package Practice; // package name Practice

import java.util.Scanner; // importing Scanner class so we can take user imput

public class DO1 { // class DO1 starts here


    public static void main (String [] args ){ // main method starts program


        Scanner scan = new Scanner(System.in); // making Scanner object to read keyboard input

        System.out.println("Enter your marks: " ); // asking user to type marks
        int marks = scan .nextInt(); // reading integer marks and storing in varible

        System.out.println("Enter your age :"); // asking user to type age
        int age = scan .nextInt(); // reading integer age from user

        System.out.println("Your age is a : "+age); // printing entered age
        System.out.println("Your marks are : "+marks); // printing entered marks
        }

    }
/*
 * This file shows how to take user imput from keyboard using Scanner.
 * It creates a Scanner object connected to System.in.
 * Then it asks the user for marks and age using nextInt().
 * Finally it prints both values back on the console.
 */

