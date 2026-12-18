package Practice; // package name

public class R { // class R

   // public class LogScanner {
        public static void main(String[] args) { // main method starts program

            // making an arrey of server status codes to search through
            int[] serverLogs = {200, 200, 401, 200, 500}; // Notice I removed the 404!

            // 1. Set the flag to false before we start searching
            boolean found = false; // boolean flag tracks if 404 was seen or not

            for (int i = 0; i < serverLogs.length; i++) { // looping through every item in array
                if (serverLogs[i] == 404) { // checking if current log equals 404
                    System.out.println("Error 404 found!"); // prints if 404 is found
                    // 2. We found it! Flip the flag to true.
                    found = true; // marking flag true since we found 404
                    break; // stopping loop early because search is done
                }
                // Notice: The 'else' block is completely gone from here!
            }
           if (found == false) { // if statment after loop checks if 404 was never found
               System.out.println("404 is completely missing today! "); // prints missing message

            // YOUR TURN: Write an if statement right here, OUTSIDE the loop.
            // Check if 'found' is still false. If it is, print "404 is completely missing today!"

        }
    }
}

/*
 * This program searches an integer array of HTTP codes for the number 404.
 * It uses a boolean flag variable called found that starts as false before the loop.
 * If 404 appears, it flips found to true and breaks out of the loop early.
 * After the loop ends, an if check sees if found is still false and prints a message.
 */
