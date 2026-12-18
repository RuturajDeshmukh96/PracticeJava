package scanexample; // package name for scanner examples
import java.util.*; // importing Scanner and other utility classes


public class Example { // class to add two user entered numbers
    public  static void main (String []  args){ // main method starts here

        Scanner sc = new Scanner (System.in ); // creating Scanner objct to read keyboard input

        System.out.println("Addition"); // prints title

       System.out.println("Enter the frist number"); // asking user for first number
       int a = sc.nextInt(); // reading first integer from user

       System.out.println("Enter the second number "); // asking user for second number
       int b = sc.nextInt(); // reading second integer from user


        int sum = a+ b ; // adding both numbers and storing in sum
        System.out.print("the total addition is "); // printing label without newline
        System.out.println(sum); // printng the calculated sum
        sc.close(); // closing scanner when done
    }
}

/*
This program takes two integer inputs from the user and adds them together.
It creates a Scanner object connected to System.in to read numbers from the keyboard.
After storing both inputs in variables a and b, it adds them into sum and prints it.
Finally it closes the scanner to keep things neat.
*/
