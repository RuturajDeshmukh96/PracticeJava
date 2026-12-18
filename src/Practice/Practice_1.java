package Practice; // Practice package declaration

public class Practice_1 { // class Practice_1

    public static void main (String [] args ){ // main method where program begins

        Practice_1 p1 = new Practice_1(); // creating object p1 to call non-static methods
        p1.Rohit(); // calling Rohit method
        p1.Sachin(); // calling Sachin method
        p1.Virat(); // calling Virat method
    }

    public void Rohit(){ // simple instance method named Rohit

        System.out.println("Rohit Sharma is playing pull shot Smoothly"); // prints message for Rohit
    }
    public void Virat(){ // instance method named Virat

        System.out.println("Virat kohali is  playing drive Smoothly"); // prints message for Virat
    }
    public void Sachin(){ // instance methd named Sachin

        System.out.println("Sachin ia playing Straight Drive "); // prints message for Sachin
    }
}

/*
 * This code practices creating an object and calling instance methods on it.
 * Since Rohit, Virat, and Sachin are not static, we need an objct p1 inside main.
 * Each method just prints one cricket sentence to the console.
 * Notice the methods run in the order we call them in main, not the order they are written.
 */
