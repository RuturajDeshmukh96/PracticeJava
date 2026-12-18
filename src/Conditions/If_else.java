package Conditions; // package name

public class If_else { // public class If_else

    public static void main(String[] args) { // main method starts here

        int age = 21; // variable storing person age as 21

        if (age >= 18) { // checking if age is 18 or more

            System.out.println("You are able to vote in election "); // prints when condition is true
        } else { // runs if age is below 18

            System.out.println("you are not able to vote "); // prints when not eligible
        }
    }
}

/*
 * Summary: This file covers a basic if-else consept for voting eligibility.
 * It sets age to 21 and checks whether age >= 18.
 * Since 21 is greater than 18, the if block exicutes
 * and prints that the person can vote in the election.
 */
