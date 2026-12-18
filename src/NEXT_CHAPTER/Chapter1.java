package NEXT_CHAPTER; // package name

public class  Chapter1 { // class practicing different array types and length

    public static void main (String [] args ){ // main method begins here
        System.out.println("Printing The functions of Array "); // prints title

        int []  marks = {66,55,44,11,22,33,}; // integer array with 6 numbers
        float [] score = {61.1f,88.9f,86.9f}; // float array for decimal scores
        String [] names = {"Raj","Ratn ","Rohan","Jayesh "}; // string array for names
        System.out.println(marks.length); // printing how many items are in marks
        System.out.println(score [2]); // printing the 3rd item (index 2) of score
        System.out.println(names.length ); // printing size of names arrey
    }
}

/*
This programe shows three different data types stored in arrays: int, float, and String.
It checks the total number of elements using the .length property on marks and names.
It also accesses a specific element from the float array using index 2.
Helpful quick check for array syntax and length usage.
*/