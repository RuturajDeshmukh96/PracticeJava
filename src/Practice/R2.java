package Practice; // Practice package

public class R2 { // class R2
   // public class MaxFinder {
        public static void main(String[] args) { // main method where execution begins

            // Response times in milliseconds
            int[] responseTimes = {120, 340, 800, 210, 90}; // array storing response times

            // 1. Assume the first one is the biggest to start
            int maxTime = responseTimes[0]; // holding largest value found so far

            // 2. Loop through the array (We can start at index 1, since we already looked at 0!)
            for (int i = 1; i < responseTimes.length; i++) { // lopp checks remaining elements from index 1

                // YOUR TURN:
                if (responseTimes[i]>maxTime){ // compairing current element with maxTime
                    maxTime=responseTimes[i]; // updating maxTime when bigger number is found
                }
                // Write an 'if' statement checking if the current item ( responseTimes[i] )
                // is GREATER than your current 'maxTime'.
                // If it is, update maxTime to equal responseTimes[i].


            }

            // 3. Print the final result
            System.out.println("The slowest database query took: " + maxTime + "ms"); // prints highest time found
        }
    }

/*
 * This code finds the maximum value inside an integer array of query times.
 * First it assumes index 0 is the biggest number and saves it in maxTime.
 * Then a for loop checks each next element and replaces maxTime if a larger one appears.
 * At the end, it prints out the slowest query time in milliseconds.
 */

