package scanexample; // package name
import java.util.*; // importing java.util for Scanner
public class practice { // class for 4-subject percentage calculation
    public static void main (String [] args ){ // main methd starts execution

        Scanner scan = new Scanner (System.in); // creating Scanner object

        System.out.println("Enter maths  marks "); // asking math marks
        int math = scan .nextInt(); // reading math input

        System.out.println("Enter sci marks"); // asking science marks
        int sci = scan . nextInt (); // reading sci input

        System.out.println("Enter eng marks"); // asking english marks
        int eng = scan . nextInt (); // reading eng input

        System.out.println ("Enter the java marks " ); // asking java marks
        int java = scan . nextInt(); // reading java input

        Float percentage =( (math + sci + eng + java)/400.0f)*100; // adding 4 marks and dividing by 400.0f

        System.out.println("total percentage is thee :"); // printing label

        System.out.println(percentage); // printng final percentage

    }
}

/*
This file practices taking multiple inputs from the keyboard and doing math with them.
It asks the user for four subject marks: math, sci, eng, and java.
Then it computes the percentage out of 400 using float division so decimals are kept.
Finally, it prints the total percentage to the console.
*/
