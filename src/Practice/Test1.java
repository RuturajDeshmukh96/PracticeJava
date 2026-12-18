package Practice; // Practice package declaration
import java.util.*; // importing java.util for Scanner

public class Test1 { // class Test1
    public static void main(String[] args) { // main method starts program

        Scanner scan = new Scanner(System.in); // creating Scanner object for user input
   // input from user
        int[] marks = new int[5]; // creating empty int arrey of size 5

        System.out.println("Enter the 5 students percentage % :"); // asking user to enter 5 scores
        for (int i = 0; i < marks.length; i++) { // first loop fills each index from user input
            marks[i] = scan.nextInt(); // storing typed number into marks[i]
        }

        System.out.println("Stud who get great than 70 %:"); // heading for filtered output
        for (int i = 0; i < marks.length; i++) { // second loop reads back through marks array
            if (marks[i] > 70) { // conditon checks if student scored more than 70
                System.out.println(marks[i]); // printing score that passed condition
            }
        }

        scan.close(); // closing Scanner resource
    }
}

/*
 * This program takes 5 student percentages from the user and stores them in an array.
 * It uses two for loops: the first loop reads 5 integers with Scanner into marks.
 * The second loop checks every item in marks with an if statement.
 * Only scores greater than 70 are printed out before closing the Scanner.
 */