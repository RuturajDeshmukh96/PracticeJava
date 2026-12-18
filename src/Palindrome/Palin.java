package Palindrome; // package name

public class Palin { // class Palin declared here

    public static void main(String[] arg) { // main method starts


        int number = 121; // hardcoded number to check
        int reverse = 0; // varible to store reversed digits
        int orignal = number; // keeping copy of original number

        while (number > 0) { // loop runs while digits are left in number

            int rem = number % 10; // taking last digit
            reverse = reverse * 10 + rem; // shifting reverse left and adding rem

            number = number / 10; // dropping last digit from number


        }
        System.out.println("this is oringnal numbeer " + orignal); // showing original number
        System.out.println("this is reverse number " + reverse); // showing reversed number

        if (orignal == reverse) { // checking if both numbers match

            System.out.println("this is the palindrome number  "); // prints if palindrome
        } else { // else block runs if they dont match
            System.out.println("'this is not palindrome nummber "); // prints if not palindrome
        }


    }
}

/*
 * This programe checks whether a fixed number (121) is a palindrome.
 * A while loop extracts digits from the end using % 10 and builds the reverse.
 * After the loop finishes, it prints both the original and reversed numbers.
 * Using an if-else statment, it checks if both match and prints the final result.
 */