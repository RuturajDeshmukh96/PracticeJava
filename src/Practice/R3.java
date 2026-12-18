package Practice; // Practice package declaration

public class R3 { // class R3
  //  public class BinarySearcher {
        public static void main(String[] args) { // main method starts here

            // 1. Our sorted database
            int[] orderIds = {101, 205, 399, 410, 550, 680, 720}; // sorted array of order IDs
            // storing the number we want to search in array
            int target = 550; // The order we want

            // 2. Our sticky notes (Left side and Right side)
            int left = 0; // starting index of search range
            int right = orderIds.length - 1; // ending index of search range

            // 3. Keep searching as long as the left and right haven't crossed
            while (left <= right) { // loop runs while search window is valid

                // Find the exact middle index
                int mid = (left + right) / 2; // calculating midle index

                // YOUR TURN:
                if (orderIds[mid] ==  target){ // checking if middle item matches target
                    System.out.println("Found at index" + mid ); // prints index where target was found
                    break; // exits loop once target is matched
                }
                // Write an 'if' statement checking if orderIds[mid] is exactly equal to the target.
                // If it is, print "Found the order at index: " + mid
                // Then write 'break;' to stop the loop.


            }

    }


}

/*
 * This file is a binary search practice exercise on a sorted array.
 * It sets left and right pointers and calculates the middle index inside a while loop.
 * When orderIds[mid] matches target (which happens right away for 550), it prints mid and breaks.
 * Note that left/right updates for other targets are not added yet, so it exicutes for mid hits.
 */
