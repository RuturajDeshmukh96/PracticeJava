package DSA; // package name

// class to find factorial of a number
public class Fact {
   // int n = 0 ;
    // static method that calculates factrial of n
    public static void factoral (int n ){
        int fact = 1 ; // starts at 1 because multiplying by 0 gives 0
        // loop counts down from n to 1
        for (int i = n; i >= 1; i--){
            fact = fact * i ; // multiplying fact by current i

        }
        System.out.println(fact); // printing final factorial answer
    }

    // main method starts execution
    public static void main(String [] args ) {
        factoral(5); // calling factoral methd with 5 (5*4*3*2*1 = 120)

    }
}

/*
 * This file calculates the factorial of a given number using a for loop.
 * factoral() takes an integer n and multiplies all numbers from n down to 1.
 * The result is stored step by step in fact starting from 1.
 * In main we pass 5 to factoral() so it prints 120 on screen.
 */
