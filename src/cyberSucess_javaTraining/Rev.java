package cyberSucess_javaTraining; // package name

// class for quick revision of method, loop and if-else
public class Rev {
    // method that checks if number n equals 5
    public void check (int n) {
        if (n == 5) System.out.println("Five"); // prints Five when n is 5
        else System.out.println("Hive"); // prints Hive for all other numbers
    }
    // main method where code begins
    public static void main (String [] args ) {
        Rev d = new Rev(); // making objct of Rev class

        // loop runs from 1 to 10
        for (int i = 1; i <= 10; i++) {

            d.check(i); // calling check methd for each number i
        }

        System.out.println("This is revison : "); // final print line
    }
}

/*
 * This short programe revises objects, methods, for loop, and if-else.
 * check() takes an int and prints Five only if it is 5, otherwise Hive.
 * Main method runs a loop from 1 to 10 and calls check() each time.
 * At the end it prints a simple revision message.
 */
