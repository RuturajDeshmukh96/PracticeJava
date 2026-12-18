package Practice; // package name for grouping our practice files

public class Avg { // defining class Avg
    public static void main(String [ ] args ) { // main method starts here
        int[] score = {55, 99, 84, 55, 66, 77,}; // creating an int arrey with 6 score values

        int sum = 0; // varible to store total sum starting from 0

    // for-each loop goes through each number in score one by one
    for (int ran : score ){
        sum = sum + ran; // adding current score value into sum


    }
        System.out.println("The Addition of this array is a "  + sum); // prints total sum of all numbers
     System.out.println("The average of this array is a "+ sum/score.length); // calulating average by dividing sum by array length

    }
}
/*
 * This programe finds the total sum and average of numbers in an arrey.
 * It uses a for-each loop to add every item into the sum variable.
 * After the loop finishes, it prints the total sum first.
 * Then it divides sum by score.length to show the average value.
 */
