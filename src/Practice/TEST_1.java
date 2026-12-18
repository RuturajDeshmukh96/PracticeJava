package Practice; // Practice package declaration

public class TEST_1 { // class TEST_1
    public static void main(String[] args) { // main method starts here
        long a = 9999999999l; // long varible with 'l' at end because number is too big for int
        System.out.println(a); // printing the large long numbr

    }
}

/*
 * This small file shows how to store a big integer using the long data type.
 * A normal int cannot hold 9999999999, so we add an 'l' at the end to make it a long literal.
 * Without the 'l' (or 'L'), Java would give a compile error saying integer number too large.
 * Finally System.out.println prints the stored value to the console.
 */