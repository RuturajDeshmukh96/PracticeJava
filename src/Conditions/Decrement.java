package Conditions; // package declaration

public class Decrement { // public class Decrement

    public static void main(String[] args) { // main method starts here
/*

        for (int a = 100; a >= 95; a--) {
            System.out.println(a);

        }
    }
}
*/

        // for loop starting at 47 and decreasing by 1 till 45
        for (int a = 47; a >= 45; a--) { // a-- reduces a by 1 each round
            System.out.println(a); // prints current value of a
        }
    }
}

/*
 * Summary: This programe shows how a decrementing for lopp works in Java.
 * Variable a starts at 47 and keeps going down by 1 while it is >= 45.
 * In each step it prints the value (47, 46, 45) before stopping.
 * Earlier practice code is kept commented out above for refrence.
 */