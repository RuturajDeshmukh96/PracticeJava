package Practice; // Practice package declaration

import java.sql.SQLOutput; // unused import left here

public class Unary { // class Unary
    static void main() { // static main method
        int a = 10 ; // starting varible a with value 10
     //   int b = a++;
     //   int b = ++a;
       int b = --a; // pre-decreament: first a becomes 9, then 9 is stored in b
       // int b = a--;
        System.out.println("a = " + a); // prints updated a which is 9
        System.out.println("B = " + b); // prints b which is also 9
    }
}

/*
 * This short file tests unary increment and decrement operators in Java.
 * With the other options commented out, only int b = --a runs right now.
 * Pre-decrement (--a) subtracts 1 from a first and then assigns the new value to b.
 * So both a and b end up holding 9 when printed out.
 */
