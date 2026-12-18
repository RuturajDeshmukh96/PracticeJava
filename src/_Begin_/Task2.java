package _Begin_; // package declaration

public class Task2 implements Runnable{ // Task2 implements Runnable interface for thread execution
    public void print (){ // method to display which thread is running Task2
        System.out.println("Executing Time2 : "+Thread.currentThread().getName()); // printing message with active thred name
    }
    @Override // overriding Runnable's run() methd
    public void run (){ // thread runs whatever is inside run()
       print(); // calling print method here
    }
}

/*
 * Main concept: Creating a thread task with the Runnable interface.
 * Task2 defines a print() method that prints a message along with the
 * current thread's name, and run() calls it when the thread starts.
 * Used alongside Task1 and Task3 in the ExecuteTask class.
 */
