package _Begin_; // package name

public class Task3 implements Runnable{ // Task3 class implementing Runnable for threading
    public void print(){ // methd that prints Task3 execution info
        System.out.println("Executing Task3 : "+Thread.currentThread().getName()); // showing current running thread name
    }

    @Override // overriding run() method from Runnable
    public void run() { // code that runs when Thread starts
        print(); // calling print() method now
    }
}

/*
 * Main consept: Defining a Runnable task for Java threads.
 * Task3 implements Runnable and calls its print() method inside run()
 * to display the thread name executing it.
 * Together with Task1 and Task2, it is launched from ExecuteTask.
 */
