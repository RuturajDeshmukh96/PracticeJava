package NEXT_CHAPTER; // folder package name

public class Main { // class to count even and odd numbers in an array
    public static void main(String[] args) { // main method starts execution
        int[] numbers = {11, 24, 37, 42, 56, 73}; // array with mix of even and odd numbers
        int evenCount = 0; // varible to count even numbers
        int oddCount = 0; // varible to count odd numbers

        for (int i = 0; i < numbers.length; i++) { // looping through every number in the array
            if (numbers[i] % 2 == 0) { // checking if remainder after dividing by 2 is 0
                evenCount++; // increase even counter by 1
            } else { // otherwise number is odd
                oddCount++; // increase odd counter by 1
            }
        }

        System.out.println("Even numbers: " + evenCount); // printing total even count
        System.out.println("Odd numbers: " + oddCount); // printing total odd count
    }
}

/*
This program counts how many even and odd numbers exist inside an integer array.
It loops over each number and uses the modulo operator (%) to check divisibility by 2.
Depending on the result, it increments either evenCount or oddCount.
Finally it prints both totals cleanly to the console.
*/


