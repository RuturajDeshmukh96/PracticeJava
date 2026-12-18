package _Begin_; // package name for grouping beginner practice files

public class Count extends Thread { // Count class inherits Thread so it can run as a separate thred


    @Override // telling Java we are overriding Thread's run methd
    public void run(){ // code inside run() executes when thread starts
         int sum = 0 ; // varible to store the running total
        for (int i = 1; i<=  10 ; i++){ // loop runs from 1 to 10
            sum = sum + i; // adding current value of i into sum
            System.out.println("Sum :" + sum); // printing the updated sum each step
        }
        try{ // try block to handle possible thread pause error
            Thread.sleep(12); // pausing this thread for 12 milliseconds
        } catch (InterruptedException e) { // catching error if another thread interrupts sleep
            throw new RuntimeException(e); // wrapping and throwing runtime error if interrupted
        }

    }




}

/*
 * Main consept: Multithreading by extending the Thread class.
 * This programe creates a thread task that adds numbers from 1 to 10
 * in a loop and prints the running sum at each step.
 * After the loop finishes, it pauses the thread briefly using Thread.sleep().
 */
