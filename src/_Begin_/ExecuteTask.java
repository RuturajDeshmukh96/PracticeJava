package _Begin_; // package declaration

public class ExecuteTask { // class to run Runnable tasks using threads

    public static void main(String[] args) { // main method starts execution here


        Thread t1 = new Thread(new Task1()); // creating thread t1 with Task1 objct
        Thread t2 = new Thread(new Task2()); // creating thread t2 with Task2 object
        Thread t3 = new Thread(new Task3()); // creating thread t3 with Task3 object

        t1.start(); // starting thread 1 to exicute Task1
        t2.start(); // starting thread 2 to execute Task2
        t3.start(); // starting thread 3 to execute Task3


    }
}

/*
 * Main concept: Running Runnable implementations with Thread objects.
 * This program passes Task1, Task2, and Task3 into three Thread instances
 * and calls start() on each of them.
 * All three tasks run concurrently and print their thread names.
 */