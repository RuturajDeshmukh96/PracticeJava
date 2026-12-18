package FACTORIAL; // package folder
import java.util.Scanner ; // importing Scanner to get user input
public class Recur { // class practicing Scanner with different data types
    public static void main (String [] args ){ // main method where program begins

        Scanner S = new Scanner (System.in); // creating Scanner object S

        System.out.println("enter your age "); // asking user to type age
        int age = S.nextInt(); // reading integer input for age

        System .out.println("enter your name "); // asking user to type name
        String name = S.next(); // reading single word strng for name

        System.out.println("enter your city "); // asking user to type city
        String city = S.next(); // reading single word string for city

        System.out.println("your name is :" + name ); // printing entered name
        System.out.println("your age is :" + age ); // printing entered age
        System.out.println("your city is " + city ); // printng entered city
    }
}

/*
 * Study Note Summary:
 * Even though it is in the FACTORIAL folder, this file practices Scanner input.
 * It takes an int (age) and two Strings (name and city) from the user.
 * Then it prints all three values back out to the console one by one.
 */
