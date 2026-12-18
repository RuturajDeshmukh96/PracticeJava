package scanexample; // package name
import java.util.*; // importing Scanner
public class pass { // class to check exam pass or fail
    public static void main(String[] args) { // main method starts here

        int m1, m2, m3; // declaring three int varibles for 3 subjects

        Scanner scan = new Scanner(System.in); // scanner to read marks

        System.out.println("enter your eng marks "); // prompt for english
        m1 = scan.nextInt(); // storing english marks

        System.out.println("enter your math  marks"); // prompt for math

        m2 = scan.nextInt(); // storing math marks

        System.out.println("enter your sci marks"); // prompt for science
        m3 = scan.nextInt(); // storing science marks
        float avg = ((m1 + m2 + m3) / 300) * 100; // calulating average percentage (integer division happens before * 100)
        System.out.println(avg); // prints the calculated avg

        if (avg >= 40 && m1 >= 33 && m2 >= 33 && m3 >= 33) { // checking overall avg >= 40 AND every subject >= 33


                System.out.println("congratultions you are passed the exam  "); // prints pass message

            } else{ // runs if any condition above fails


            System.out.println("failed"); // prints fail message
        }

    }
}

/*
This program checks if a student passed or failed based on three subject marks.
It takes marks for English, Math, and Science from the user using Scanner.
To pass, the overall average must be at least 40 and each subject must be 33 or higher.
The if-else statment uses && so all conditions have to be true at once.
*/





