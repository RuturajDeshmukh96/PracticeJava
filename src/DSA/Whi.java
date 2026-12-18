package DSA; // package declaration

// class to practice while loop and break statment
public class Whi {
    // main method (without public/args in this file)
    static void main() {

        int a = 15 ; // starting value 15
        // while lopp runs as long as a is greater than 10
        while (a >10){
            System.out.println("a greater  than 10"); // prints message
            //System.out.println(a);
              a--; // decreases a by 1
            break; // stops the loop immediately after first run
        }
        }
    }

/*
 * This short file practices how while loop and break work in java.
 * It sets a to 15 and checks the condtion (a > 10).
 * After printing once and reducing a with a--, break exits the loop early.
 * Because of break, the message prints only one time instead of five times.
 */
