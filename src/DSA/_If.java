package DSA; // package name
import java.util.Scanner; // importing Scanner to take input
// class to find which number looks bigger using if-else if
public class _If {

    // main method without public/args
    static void main() {
        Scanner  sc = new Scanner(System.in); // creating scanner objct
        System.out.println("1st number a"); // asking for first number
        int a = sc.nextInt(); // reading a
        System.out.println("2nd number b"); // asking for second number
        int b = sc.nextInt(); // reading b
        System.out.println("3rd number c"); // asking for third number
        int c = sc.nextInt(); // reading c
        ; // empty statement (left as is)
        // checking if a is bigger than b
        if (a > b ){
            System.out.println("a is great "); // prints if a > b is true
        }else if (b > c ){ // otherwise checks if b is bigger than c
            System.out.println("b is great "); // prints if b > c is true
        }else if (c > a ){ // otherwise checks if c is bigger than a
            System.out.println("c is great "); // prints if c > a is true
        }
    }
}

/*
 * This programe practices taking three numbers and checking if-else if conditions.
 * Scanner reads three integer varibles a, b, and c from the user.
 * It checks (a > b), then (b > c), and then (c > a) in order.
 * Whichever condition is true first gets its message printed on screen.
 */
