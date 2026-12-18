package Practice; // package Practice declaration

public class Cricket { // class Cricket starts here
    
    public static void main(String[]args){ // main method runs first

        rohit(); // calling static method directly without object
        Cricket p1 = new Cricket(); // making an objct p1 to call non-static method
        p1.virat(); // calling non-static method using p1
        dhoni(); // calling static method that returns an int
        
    }
    // static method with no return value (void)
    public static void rohit(){
        
        System.out.println("Rohits static method with void return type"); // printing message for rohit method
    }
    // non-static method needs an object to be called
    public void virat(){

        System.out.println("Virats non-static method with void return type"); // printing message for virat method
    }
    // static method with int retun type
    static int dhoni(){

        System.out.println("Dhoni static method with int return type"); // printing message for dhoni method
        int i = 0; // local variable i set to 0
        return i; // sending back 0 to caller
        
    }
}
/*
 * This program teaches the difference between static and non-static methods.
 * Static methods like rohit() and dhoni() can be called directly inside main.
 * Non-static method virat() needs an objct like p1 to run.
 * It also shows void methods vs a method with an int retun type.
 */
