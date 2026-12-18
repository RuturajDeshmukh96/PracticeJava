package Practice; // Practice package declaration

public class Tst2 { // class Tst2
    static void main() { // static main method
        int a = 11 ; // integer a set to 11
        int b = 2 ; // integer b set to 2
        int c = 3 ; // integer c set to 3
        //int d = 4 ;

        if (a > b ){ // cheking if a is greater than b
            System.out.println("a is great "); // prints this becuase 11 > 2 is true
        }else if (b > c ){ // only checked if first condition was false
            System.out.println("b is great "); // prints when b > c
        }else if (c > a ){ // checked only if earlier conditions were false
            System.out.println("c is great "); // prints when c > a
        }else   { // fallback block if all conditions fail
            System.out.println(" enter valid no ..."); // prints default message
        }
    }
}

/*
 * This file practices the if - else if - else ladder in Java.
 * It sets three numbers a, b, and c and tests conditions from top to bottom.
 * Because a > b is true right away (11 > 2), Java prints "a is great " and skips the rest.
 * Only the first matching branch in an else-if chain runs.
 */
