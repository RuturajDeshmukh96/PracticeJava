package _Begin_; // package name

public class Swap { // class to swap two numbers using a temp varible
    public static void main (String [] args ){ // main method starts here
        int a = 1 ; // first number a is 1
        int b = 2 ; // second number b is 2

        int c = a ; // saving value of a inside temp variable c
        a=b; // putting b's value into a
        b=c; // putting saved value c (old a) into b
        System.out.println(a); // printing new value of a (2)
        System.out.println(b); // printng new value of b (1)
    }

}

/*
 * Main concept: Swapping two variables using a third temporary variable.
 * This program swaps the values of a and b by temporarily storing a in c
 * before overwriting a with b and then b with c.
 * Finally it prints both swapped values to the console.
 */
