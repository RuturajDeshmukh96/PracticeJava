package _Begin_; // package declaration

public class Swap1 { // class to swap two numbers without a third variable
    public static void main (String []ars) { // main method
    int a = 10 ; // starting value of a is 10
    int b = 5; // starting value of b is 5
    a= a+b; // now a holds sum (10 + 5 = 15)
    b= a-b ; // subtracting old b from sum gives old a (15 - 5 = 10)
    a= a - b ; // subtracting new b from sum gives old b (15 - 10 = 5)
        System.out.println(a); // printing swapped value of a
        System.out.println(b); // printing swapped valus of b
    }

}

/*
 * Main consept: Swapping two numbers without any extra variable.
 * This program uses simple addition and subtraction tricks on a and b
 * to exchange their values in place without a temp variable.
 * At the end, it prints both numbers after swapping.
 */
