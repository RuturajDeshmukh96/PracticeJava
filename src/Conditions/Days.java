package Conditions; // package folder name
import java.util.*; // importing Scanner and utility classes
public class Days { // public class Days
    public static void main(String [] args) { // main method starts here

        System.out.println("Enter the days : "); // asking user to type a day number

        Scanner scan = new Scanner(System.in); // creating Scanner objct for input

        int day = scan.nextInt(); // storing user number in day varible
        switch (day) { // switch statement checking value of day

            case 1 -> System.out.println("Sunday"); // prints Sunday if day is 1
            case 2 -> System.out.println("Monday"); // prints Monday if day is 2
            case 3 -> System.out.println("Tuesday"); // prints Tuesday if day is 3
            case 4 -> System.out.println("Wednsday"); // prints Wednesday if day is 4
            case 5 -> System.out.println("Thursday"); // prints Thursday if day is 5
            case 6 -> System.out.println("Friday"); // prints Friday if day is 6
            case 7 -> System.out.println("Saturday"); // prints Saturday if day is 7

            default -> System.out.println("Enter only week days :"); // runs if number is not between 1 and 7
        }

    }
}

/*
 * Summary: This program maps numbers 1 to 7 to weekday names using switch.
 * It reads an integer from the user with Scanner.
 * Arrow switch cases print the matching day name directly,
 * and default handles any invalid number entered.
 */
