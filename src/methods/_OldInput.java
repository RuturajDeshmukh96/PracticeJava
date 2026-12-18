package methods; // package declaration

import java.io.BufferedReader; // importing BufferedReader to read text input
import java.io.InputStreamReader; // importing InputStreamReader to convert byte stream to chars
import java.io.IOException ; // importing IOException for input error handling

public class _OldInput { // public class declaration
    public static void main(String[] args) throws IOException { // main method declaring throws IOException for readLine()

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in)); // setting up BufferedReader for keyboard inpt

        System.out.print("Enter your name: "); // prints prompt on same line (print instead of println)
        String name = reader.readLine(); // reads user's name as a String

        System.out.print("Enter your lucky number: "); // asks user for lucky number
        String numberInput = reader.readLine(); // readLine always gives String, so saving as text first
        int number = Integer.parseInt(numberInput); // converting String input into an int numbr

        System.out.println("Hello " + name + ", your number is " + number); // prints final greeting with name and number
    }
}

/*
 * Summary: This programe shows the older Java way of reading user input using BufferedReader.
 * Since BufferedReader.readLine() can fail, main uses throws IOException to handle input errors.
 * Any number typed by the user comes in as a String first, so Integer.parseInt() converts it to int.
 * Finally it prints out the user's name and parsed lucky number together.
 */
