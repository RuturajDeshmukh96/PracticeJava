package _Begin_; // package declaration
import java.util.Scanner; // importing Scanner to take user input from keyboard

public class D2A { // class for checking input and finding factorial

    static void main() { // main method
        Scanner sc = new Scanner(System.in); // creating Scanner object to read input
        System.out.println("Enter a number : "); // asking user to type a numbr
        int z = sc.nextInt(); // reading integer typed by user into z
        int a = 1 ; // varible to store factorial result starting from 1


        if (z < 10 ){ // checking if entered number is less than 10
            System.out.println("Error"); // printing Error when number is under 10
        }else { // runs when z is 10 or bigger
            for (int i = 1; i <= z; i++) { // loop from 1 up to z
                a = a * i; // multiplying a by i each time
            }
        }



        System.out.println(a); // printing final value of a
    }
}

/*
 * Main concept: User input with Scanner, if-else condition, and for loop.
 * This program asks the user for a number and checks if it is below 10.
 * If it is 10 or more, it calculates its factorial in variable a;
 * otherwise it prints Error and outputs the default value 1.
 */
