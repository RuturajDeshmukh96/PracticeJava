package _Begin_;

public class Counter {
    public static void main (String [] args ){
        TimerThread t1 = new TimerThread();
        TimerThread t2 = new TimerThread();
        TimerThread t3 = new TimerThread();

        t1.start();
        t2.start();
        t3.start();

    }
}
