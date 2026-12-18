package FACTORIAL; // package folder name

public class Fact { // class to find factorial of a fixed number
    public static void main (String [ ]  args ){ // main method where program starts

        System.out.println("this is printing  the factorial number"); // printing heading message

        int  number =5 ; // varible holding the number we want factorial for
        int fact = 1; // starting answer variable as 1

        for (int i = 1 ; i<= number ; i++){ // lopp runs from 1 up to 5

            fact = fact * i ; // multiplying current fact with i each time

        }
        System.out.println(number  + "" + "'s factorial is " + fact); // printing final factorial answer
    }

}

/*
 * Study Note Summary:
 * This program calculates the factorial of 5 using a simple for loop.
 * It starts with fact = 1 and multiplies it by every number from 1 to 5.
 * At the end, it prints out 120 as the factorial result.
 */
