package NEXT_CHAPTER; // package name

public class Array4 { // class to print a String array

    public static void main(String[] args) { // main method starts here
        System.out.println("printing the array"); // simple message before loop
        String[] Names = {"Ruturaj ", "Shahu", "Deshmukh"}; // making a String array with 3 names
        for (int i = 0; i < Names.length; i++) { // loop runs 3 times using array length
            System.out.println(Names[i]); // printing each name at index i
        }
    }
}

/*
This file practices storing text values inside a String arrey and printing them.
We put three name strings into Names and loop through them with a for loop.
The Names.length property makes sure the loop stops cleanly at the last item.
Simple example for looping over String arrays in Java.
*/