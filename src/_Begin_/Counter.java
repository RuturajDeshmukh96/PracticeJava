package _Begin_; // package declaration for _Begin_ folder

public class Counter { // class to launch multiple timer threads
    public static void main (String [] args ){ // starting point of the programe
        TimerThread t1 = new TimerThread(); // making first TimerThread object
        TimerThread t2 = new TimerThread(); // making second TimerThread object
        TimerThread t3 = new TimerThread(); // making third TimerThread objct

        t1.start(); // starting first timer thread
        t2.start(); // starting second timer thread
        t3.start(); // starting third timer thread

    }
}

/*
 * Main concept: Multithreading with multiple thread instances.
 * This class makes three TimerThread objects and launches them
 * together using start(). All three threads count and print
 * timer values at the same time in the console.
 */
