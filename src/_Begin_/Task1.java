package _Begin_; // package name

public class Task1 implements Runnable { // Task1 implements Runnable so a Thread can run it
    public void print(){ // custom methd to print task message
        System.out.println("Executing Task1 : " + Thread.currentThread().getName() ) ; // prints task name and current thred name
    }
    @Override // overriding run() from Runnable interface
    public void run (){ // entry point when a thread starts this task
        print(); // calling print() method inside run
    }
}

/*
 * Main concept: Implementing the Runnable interface for multithreading.
 * This class defines a simple task (Task1) whose run() method calls print()
 * to show the name of the thread running it.
 * It is used by ExecuteTask to run multiple tasks concurrently.
 */
