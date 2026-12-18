package methods; // this file belongs to methods package
public class Example { // public class named Example

    public static void main(String[] args) { // main method where program starts
          // int
        int marks = 90; // varible storing student marks
        int passing_marks = 45; // minimum marks needed to pass

        if (marks >= passing_marks) { // checking if marks is greater than or equal to passing marks
            System.out.println("Student is passed "); // runs when condtion is true
        } else { // runs when if condition is false
            System.out.println("Student is failed"); // prints fail message
        }
    }


}

/*
 * Summary: This programe checks whether a student passed or failed using an if-else statement.
 * It stores marks and passing_marks in two integer variables and compares them with >=.
 * If marks are 45 or higher it prints passed, otherwise it prints failed.
 * This is a basic conditional logic practice inside the main method.
 */