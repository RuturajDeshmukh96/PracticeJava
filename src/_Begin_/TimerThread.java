package _Begin_; // package declaration

public class TimerThread  extends Thread { // extending Thread class to make a timer thread

    @Override // overriding run() method from Thread
    public void run (){ // runs automatically when start() is called
        for (int i = 1 ; i <= 1000 ;  i ++ ) { // lopp counting from 1 up to 1000
            System.out.println("Timer : " + i); // printing current timer count
            try { // try block because Thread.sleep can throw an exception
                Thread.sleep(10); // pausing the thred for 10 milliseconds
            } catch (InterruptedException e) { // handling interruption if thread sleep is stopped
                e.printStackTrace(); // printing error details if interrupted
            }
        }
    }
}

/*
 * Main concept: Creating a custom Thread subclass with sleep().
 * TimerThread loops from 1 to 1000, prints the timer count on each step,
 * and pauses for 10 milliseconds between prints using Thread.sleep().
 * Multiple instances of this class are started together in Counter.java.
 */
