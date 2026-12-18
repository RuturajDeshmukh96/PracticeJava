package scanexample; // package name

import java.util.Scanner; // importing Scanner class specifically

public class Sc // class name

{
    public static void main(String args[]) // main method starts here
    {
        Scanner sc = new Scanner(System.in); // creating Scanner objct for user input

        System.out.println("lets Add The numbers "); // greeting message

        System.out.println("Enter the first number"); // asking first number
        int a = sc.nextInt(); // storing first number in a

        System.out.println("Enter second number"); // asking second number
        int b = sc. nextInt(); // storing second number in b

        int sum = a + b ; // adding a and b into sum varible
        System.out.print( "The Addition of A and B is "); // printing text without newline
        System.out.println(sum); // printing the answer
        sc.close(); // closing scanner resource

    }
}

/*
This basic program adds two numbers typed by the user.
It uses java.util.Scanner to read two integer values a and b from the keyboard.
After calculating the sum, it displays the result and closes the scanner.
Good beginner exercise for practicing input and output in Java.
*/
