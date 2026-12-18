package NEXT_CHAPTER; // package name for this folder

public class Array { // class to learn basic array creation
    public static void main (String []  args){ // main method runs first


        int [] marks = new int  [5]; // making an int array of size 5 (index 0 to 4)

       marks [0]= 10; // storing 10 at first position (index 0)
       marks [1] = 11; // storing 11 at index 1
       marks [2] = 9; // storing 9 at index 2
       marks [3] =13; // storing 13 at index 3
       marks [4] = 14; // storing 14 at last index 4
       System.out.println(marks [0]); // printng the value at index 0

    }
}

/*
This basic programe shows how to create an integer array using the new keyword.
We allocate space for 5 numbers and fill each index from 0 to 4 manually.
At the end, it prints out only the first element stored at index 0.
Good starting point for learning zero-based indexing in Java arrays.
*/
