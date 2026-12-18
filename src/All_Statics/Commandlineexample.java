package All_Statics; // package for static and command line examples
import java.util.*; // importing utility package for Arrays.toString
public class Commandlineexample { // class to check command line arguments

    public static void main(String[] raje) { // raje arrey receives words passed from command line

        // for-each loop goes over every string in raje
        for (String jdk : raje) {
            System.out.println(jdk); // printng current argument one by one
            System.out.println(Arrays.toString(raje)); // printing whole arguments array as a string


        }
    }
}

/*
 * Summary: This small program shows how command line arguments work in Java's main method.
 * The String[] raje parameter holds any values passed when running the program.
 * A for-each loop prints each argument individually and also prints the full array using Arrays.toString.
 * If no arguments are passed when running, the loop simply does not run.
 */