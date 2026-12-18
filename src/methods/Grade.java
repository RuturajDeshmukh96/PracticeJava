package methods; // package declaration

public class Grade { // main public class
    public static void main (String [] args){ // main method to start execution

        int marks = 90 ; // variable storing marks value

        if (marks >= 90){ // checking first condtion for grade A
            System.out.println("passed with grade A "); // prints grade A if marks >= 90
        } else if (marks>= 80 ){ // checking second condition if first was false
            System.out.println("Passed with Grade B"); // prints grade B if marks >= 80
        }  else if (marks<= 45){ // checking if marks is 45 or below
            System.out.println("Hard luck you failed..!"); // prints fail mesage


        }



    }

}

/*
 * Summary: This file uses an if / else-if ladder to decide a student's grade from their marks.
 * It checks marks against 90 for Grade A, 80 for Grade B, and 45 or less for failing.
 * Because marks is set to 90, the first if condition matches and prints Grade A.
 * Overall it helps practice checking multiple conditions in order from top to bottom.
 */
