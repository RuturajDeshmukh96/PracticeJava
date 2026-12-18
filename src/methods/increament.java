package methods; // package declaration

public class increament { // public class for increment practice


    public static void main(String [] args){ // main method

        int y = 2 ; // setting y to 2
        int z = 5 ; // setting z to 5
        System.out.println(  ++ y *8); // pre-increment: y becomes 3 first, then 3 * 8 = 24 is printed

        int a = 10 ; // variable a starts at 10

        int j = 10 ; // varible j starts at 10

        System.out.println(++a * j); // pre-increment: a becomes 11 first, then 11 * 10 = 110
        System.out.println( z++); // post-increment: prints z (5) first, then z becomes 6
        System.out.println(++ z); // pre-increment: z becomes 7 first, then printng 7
    }
}

/*
 * Summary: This file explains the difference between pre-increment (++x) and post-increment (x++).
 * With ++x, the value goes up by 1 before being used in math or printing.
 * With x++, the current value is printed or used first, and then x increases by 1 afterwards.
 * Running these examples helps understand operator order in Java expressions.
 */
