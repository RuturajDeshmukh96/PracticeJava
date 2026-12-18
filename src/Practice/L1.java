package Practice; // package name

public class L1 { // class L1 starts here
   public  static void main(String [] args) { // main method starts
        int sum = 0; // variable to store running sum starting at 0
        int fact = 1; // variable to store factorial starting at 1
        // for lopp runs from i = 1 up to 10
        for (int i = 1; i <= 10; i++) {

            fact = fact * i; // multiplying fact by i for factorial
            sum = sum + i; // adding i into sum


        }

        System.out.println(sum ); // prints sum of numbers 1 to 10
        System.out.println(fact); // prints factorial of 10
    }

}
/*
 * This file practices using a single for lopp for two calculations at once.
 * It keeps sum starting at 0 and fact starting at 1.
 * As i goes from 1 to 10, it keeps calulating both sum and factorial (10!).
 * After the loop finishes, it prints both answers.
 */
