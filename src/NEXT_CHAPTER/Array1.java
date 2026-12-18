package NEXT_CHAPTER; // package name

public class Array1 { // class to see how array values and reference print
    public static void main (String [] args ) { // main method starts here

        int[] marks = {11, 22, 33, 44, 55}; // creating and filling array in one line
        System.out.println(marks[3]); // printing element at index 3 (which is 44)

        System.out.println(marks); // printing array directly gives memory hashcode, not the numbers

    }
}

/*
This small file explains the difference between printing one array item vs the whole arrey object.
When we print marks[3], Java gives us the actual number stored at index 3.
When we print marks directly without an index, Java prints a weird memory address code.
Nice little reminder about how array refernces work in Java.
*/
