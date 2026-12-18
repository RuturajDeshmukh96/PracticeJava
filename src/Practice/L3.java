package Practice; // package declaration

public class L3 { // class L3 starts here
    public static void main (String [] args ){ // main method runs first
    // loop runs for i from 0 up to 9
    for (int i = 0 ; i<10 ; i ++){
        // conditon checks if remander is not 0 (means odd)
        if (i % 2 != 0){
            System.out.println(i+" "+"Odd"); // prints number and Odd
        }else { // runs when remainder is 0
            System.out.println(i+" "+"Even"); // prints number and Even
        }
    }
}}
/*
 * This program prints whether numbers 0 to 9 are Odd or Even.
 * Unlike checking == 0 first, this uses i % 2 != 0 as the if conditon.
 * Whenever the remander is not zero, it prints Odd; else it prints Even.
 * It uses a standard for loop stopping before 10.
 */
