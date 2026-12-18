
package scanexample; // package folder name
import java.util.*; // importing java.util so we can use Scanner

public class Grade { // class for calulating percentage from 6 subject marks

    public static void main (String [] args ){ // main methd starts execution

        Scanner scan = new Scanner (System.in); // making scanner to take input from user

        System.out.println("Enter maths marks :"); // prompt for math
        int math = scan.nextInt (); // reading math marks

        System.out.println("Enterr Sci Marks : "); // prompt for science
        int sci = scan.nextInt (); // reading sci marks

        System.out.println("Enter phys Marks : "); // prompt for physics
        int phys = scan.nextInt () ; // reading physics marks

        System.out.println("Enter eng marks : "); // prompt for english
        int eng = scan.nextInt (); // reading english marks

        System.out.println("Enter data science  marks : "); // prompt for data science
        int ds = scan.nextInt (); // reading ds marks

        System.out.println("Enter java Marks : "); // prompt for java
        int java = scan.nextInt() ; // reading java marks

        Float percentage = ((math+ sci + phys + eng + ds+ java )/600.0f)*100; // dividing by 600.0f so result stays float

        System.out.println ("Grand Percentage is : "); // printing heading
        System.out.println(percentage); // printing final percentage


    }
}


/*
This program calculates a student's overall percentage across six subjects.
It uses Scanner to ask for and store marks in math, sci, phys, eng, ds, and java.
All six marks are added together and divided by 600.0f to get a decimal percentage.
At the end it prints out the grand percentage score.
*/


