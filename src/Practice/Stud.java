package Practice; // package declaration
import java .util.*; // importing util classes
public class Stud { // class Stud

    public static void main(String[] args) { // main method starts here
        System.out.println("Enter the students percentaage % :"); // prints heading line
        int[] marks = {77, 66, 88, 70, 76, 78, 10, 79}; // making an arrey of student marks

        System.out.println("  The Students who get greter than 70 % in the exam :"); // message before printing filtered marks


        for (int i = 0; i < marks.length; i++) { // loop runs from index 0 to end of marks array
            if (marks[i] > 70) { // conditon checks if current mark is strictly above 70
                System.out.println(marks[i]); // prints the mark if condition is true
            }
        }
    }
}

/*
 * This program filters an array of student marks to show scores above 70.
 * It stores 8 integer marks directly in the marks array.
 * A for loop visits every element one by one using marks.length.
 * Inside the loop, an if check prints only the marks that are greater than 70.
 */
