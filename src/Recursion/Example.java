package Recursion; // package name

public class Example { // class Example declared here

    public static void run (int n ) { // recursive method taking int paramter n
        if (n == 0 ) { // base condition when n becomes 0
            System.out.println("go"); // prints go when countdown ends
            return; // exits the method
        }

        System.out.println(n); // prints current number n
        run(n-1 ); // calls run again with one less number
    }

    public static void main(String[] args) { // main method starts execution
        System.out.println("Start CountDown"); // prints header message
        run(5); // starts recursive countdown from 5
    }
}

/*
 * A beginner recursion consept showing a simple countdown from 5 to 1.
 * Each call to run(n) prints n and then calls run(n - 1) on itself.
 * When n reaches 0, the if block prints go and returns to stop the calls.
 * Overall it works like a countdown timer without writing any for or while loop.
 */
