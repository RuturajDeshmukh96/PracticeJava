package _Begin_; // package where this class lives

public class Count1 { // main driver class to run multiple threads
    public static void main (String[] args ) { // main method where program execution begins
        Count  t = new Count(); // creating first Count thread objct
        Count  s = new Count(); // creating second Count thread object
        Count  v = new Count(); // creating third Count thread object

        t.start(); // starting thread t so its run() methd runs
        s.start(); // starting thread s in parallel
        v.start(); // starting thread v in parallel


    }
}

/*
 * Main concept: Running multiple threads at the same time.
 * This file creates three Count thread objects and starts all of them
 * using the start() method so they run concurrently.
 * Each thread runs its own 1 to 10 sum loop independently.
 */
