package FACTORIAL; // package name

public class FACT6 { // class for simple factorial without Scanner
    public static void main (String [] raje ){ // main method starts program
       int number = 5; // fixed number set to 5
               int fact = 1; // starting answer variable at 1

        for (int i = 1 ; i <= number ; i++){ // loop runs 5 times from 1 to 5
            fact = fact * i ; // multiplying fact by i each turn
        }
        System.out.println(fact); // printing only the final answer
    }
}

/*
 * Study Note Summary:
 * A short programe that finds the factorial of a hardcoded number 5.
 * No user input is taken here; it just loops from 1 to 5 and multiplies values.
 * After the loop ends, it prints the result 120 directly.
 */
