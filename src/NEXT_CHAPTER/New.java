package NEXT_CHAPTER; // package name

public class New { // class for searching a number inside an array


        public static void main(String[] args) { // main method starts here
            int[] items = {101, 204, 305, 402, 509}; // array of item numbers
            int target = 509; // number we want to search for
            int foundIndex = -1; // -1 means not found yet

            for (int i = 0; i < items.length; i++) { // checking each element from start to end
                if (items[i] == target) { // checking if current item matches target
                    foundIndex = i; // saving the index where we found it
                    break; // stop loop early becuase we already found it
                }
            }

            if (foundIndex != -1) { // if foundIndex changed from -1, we found the item
                System.out.println("Found " + target + " at index: " + foundIndex); // prints index
            } else { // still -1 means target was not in array
                System.out.println(target + " is not in this array."); // prints not found message
            }
        }
    }

/*
This program does a simple linear search to find a target number in an array.
It starts with foundIndex as -1 and scans through the array with a for loop.
When it finds a match, it saves the index and breaks out of the loop early.
Then an if-else statment prints whether the number was found and at which index.
*/

