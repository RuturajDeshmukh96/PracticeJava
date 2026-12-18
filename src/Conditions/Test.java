package Conditions; // package name
import java .util.*; // importing Scanner from java.util

public class Test { // public class Test
    public static void main(String[] args) { // main method starts here

        int m1, m2, m3; // declaring three int varibles for 3 subject marks

        Scanner scan = new Scanner(System.in); // creating Scanner object for input

        System.out.println(" Enter the marks of 3 subject  "); // prints heading line

        System.out.println("Enter science marks"); // asks for science marks

        m1 = scan.nextInt(); // reads science marks into m1

        System.out.println("Enter maths marks"); // asks for maths marks

        m2 = scan.nextInt(); // reads maths marks into m2

        System.out.println("Enter the english marks "); // asks for english marks

        m3 = scan.nextInt(); // reads english marks into m3

        float percentage = ((m1 + m2 + m3) / 300.0f) * 100; // calulating percentage out of 300 using float division
        System.out.println("your total percenatge is " + percentage); // prints total percentage

        if (percentage >= 40 && m1 >= 33 && m2 >= 33 && m3 >= 33) { // checks total >= 40% AND every subject >= 33
            System.out.println("Congratulations..! you are passed successfully"); // prints pass message

        } else { // runs if any pass condition fails
            System.out.println(" Try again you are failed...!!!"); // prints fail message
        }

    }

}

/*
 * Summary: This programe checks whether a student passed or failed an exam.
 * It reads marks for Science, Maths, and English and finds total percentage.
 * Using if-else with && operator, it checks total >= 40 and each subject >= 33,
 * then prints pass or fail based on the result.
 */



