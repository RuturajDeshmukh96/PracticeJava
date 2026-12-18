package VarArgs; // package name
import java.util.Scanner; // importing Scanner to read user input
public class EX2 { // class mixing Scanner input with varargs method
     static void run(int... runs) { // varargs methd accepting multiple ints
         Scanner Scan = new Scanner(System.in); // creating Scanner objct
         int input = Scan.nextInt(); // reading one number from user
         System.out.println("user input " + input); // printing what user typed

         for (int num : runs) { // looping through all varargs numbers passed to run()


             System.out.println("this is printing the multiple inputs" + num); // printing each number
         }
     }


        public static void main (String [] args){ // main method runs first

        run(22,33,55); // calling run with 3 numbers
        run(77,88,99); // calling run again with 3 more numbers



}
}

/*
This file combines Scanner keyboard input with a varargs method named run.
Each time run is called, it first waits for the user to type one integer.
Then a for-each loop prints out every integer passed in the varargs parameter.
Useful practice for seeing how regular code and varargs work together.
*/