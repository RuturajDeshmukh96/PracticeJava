package Practice; // tells java this file is inside Practice folder

public class _Do { // class name _Do starts here

    public static void main (String [] args ){ // main methd where program starts running
        int a = 1; // making an int varible a and setting it to 1


        // do-while lopp always runs at least one time before checking
        do {
            System.out.println(a); // printing current value of a
                    a++; // increasing a by 1 each time

        }
        while (a <= 10); // keeps looping while a is 10 or less

    }
}
/*
 * This file shows how a simple do-while loop works in Java.
 * It starts a counter varible at 1 and prints numbers up to 10.
 * Even if the condition was false at first, the do block runs once.
 * Then a++ adds 1 in every round until the while condition stops it.
 */
