package Practice; // package declaration

//public class R {

    public class LogScanner { // class LogScanner starts here
        public static void main(String[] args) { // main method starts program


            int[] serverLogs = {200, 200, 401, 200, 500, 404}; // arrey holding HTTP status codes


            // looping through every index in serverLogs array
            for (int i = 0; i < serverLogs.length; i++) {


     // checking if current status code is 404
     if (serverLogs [i]== 404 ){
         System.out.println(" Error 404 found! "); // printing 404 found message
         break; // stopping the loop immediately using brek
     }else { // runs when code is not 404
         System.out.println("Not Found "); // printing Not Found for other codes
     }

            }
        }
    }
/*
 * This file searches an arrey of server status codes to spot a 404 error.
 * A for loop checks each element from index 0 to serverLogs.length - 1.
 * For non-404 codes it prints Not Found, and when 404 matches it prints Error 404 found!.
 * It then uses brek to stop the loop early as soon as 404 is found.
 */

