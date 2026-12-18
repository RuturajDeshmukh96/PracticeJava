package DSA; // package name

import java.util.Scanner; // importing Scanner class for input

// class to add two numbers entered by user
public class Scann1 {
// main method starts the program
public static void main( String [ ] args ){

    Scanner sc = new Scanner(System.in); // making Scanner objct to read keyboard
    System.out.println("Enter 1:- number "); // asking for first number
    int a = sc . nextInt(); // reading first int into a
    System.out.println("Enter 2:- number "); // asking for second number
    int b = sc . nextInt(); // reading second int into b

    int sum = a +b ; // adding a and b and storing result in sum
    System.out.println("The Answer is :- " + sum); // printng the final answer

}
}

/*
 * This file shows how to take two numbers from the user and add them.
 * Scanner reads integer inputs from keyboard using nextInt().
 * The two numbers a and b are added together and saved in sum.
 * Finally System.out.println displays the total sum on screen.
 */