package _this; // package name

public class New { // class showing how String immutability works

    static void main() { // main method starts here
        String original = "Nanu"; // creating a strng varible


        original.toUpperCase(); // calling toUpperCase without saving result, so original stays "Nanu"

        // It STILL prints "Nanu", not "NANU"!
        System.out.println("Original string: " + original); // prints "Nanu" becuase Strings cannot change in place
        original = "NANO"; // reassigning original to point to a brand new String
        System.out.println(original); // now prints "NANO"
    }
    }

/*
This file shows a classic Java consept: Strings are immutable (cannot be modified directly).
Calling original.toUpperCase() creates a new uppercase string, but since we didn't save it,
the original variable still holds "Nanu".
Only when we reassign original = "NANO" does the printed output actually change.
*/

