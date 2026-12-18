package methods; // file belongs to methods package
//mport java.awt.*;
import java.util.Scanner; // importing Scanner class so we can read user input
public class MethodEx1 { // public class named MethodEx1
    public static void main(String [] args){ // main method where program runs
    Scanner scan = new Scanner(System.in); // creating Scanner objct connected to keyboard (System.in)
    System.out.println("let's Start...!!!"); // prints start message
    System.out.println("Enter Your Name..!!!"); // prompts user to type their name
     System.out.println(" "); // prints an empty space line
       String Name =  scan.nextLine(); // reads the whole line entered by user into Name varible

       System.out.println("Let's Start the Game "+ Name); // prints greeting with the user's name
}

}

/*
 * Summary: This programe shows how to take string input from the user using Scanner.
 * First we import java.util.Scanner and create a Scanner object reading from System.in.
 * Then scan.nextLine() waits for the user to enter their name and saves it in Name.
 * Finally it prints a welcome message joining the text with the entered name.
 */