package Recursion; // package for recursion practice

public class EX2 { // class EX2 begins

    public static boolean isSorted(int[] arr, int index) { // method checks if arrey is sorted from given index

        // 1. Base Case
        // if we go toward last element return true .
        if (index == arr.length - 1) { // reached last item so everything before was sorted
            return true; // retun true to caller
        }

       //  false
        if (arr[index] > arr[index + 1]) { // if current number is bigger than next number
            return false; // not sorted so return false immediately
        }

        // 3. Recursive Call

        return isSorted(arr, index + 1); // check next pair by moving index forward
    }

    public static void main(String[] args) { // main method entry point
        int[] arr = {1, 2, 3, 4, 7,5}; // test array where 7 and 5 are out of order

        // find from 0 index
        boolean result = isSorted(arr, 0); // starting recursive check from index 0

        if (result) { // if result is true
            System.out.println(" Array is sorted "); // print sorted message
        } else { // if result is false
            System.out.println(" Array is not sorted "); // print not sorted message
        }
    }
}

/*
 * This file uses recursion to check if an integer array is sorted in ascending order.
 * The isSorted method compares arr[index] with arr[index + 1] at every step.
 * If any element is greater than the next one, it stops early and returns false.
 * Otherwise it keeps checking till the last element and prints the final result.
 */