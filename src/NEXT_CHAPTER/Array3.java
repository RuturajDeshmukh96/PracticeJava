package NEXT_CHAPTER; // folder package name



public class Array3 { // class for printing array with index numbers
    public static void main (String [] args ){ // main methd starts execution


        /*
        int [] score = {11,22,33,44,55,66,77,};
       // String name = {a,b,c,d,e,f,g,h};

        for (int i = 1 ; i >= score ; i++);
            System.out.println(score[i]);

    }
}

    */

            int[] numbers = {10, 20, 30, 40, 50}; // creating integer array with 5 values

            System.out.println("Array elements:"); // printing heading line
            for (int i = 0; i < numbers.length; i++) { // lopp runs from index 0 up to length - 1
                System.out.println("Element at index " + i + ": " + numbers[i]); // prints index and its value
            }
        }
    }

/*
This program stores five numbers in an array and prints them with their index positions.
It uses a standard for loop with counter i starting at 0 up to numbers.length.
Each time the loop runs, it displays both the current index and the matching element.
Also has some old commented-out code at the top from earlier practice.
*/