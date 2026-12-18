package Static_Instance_Blocks; // package declaration

public class FreeFire { // class FreeFire starts
    static{ // static block runs once when class loads before main
        System.out.println("The game is Downloaded"); // prints download message first
    }
    { // instance block runs every time a new object is created
        System.out.println("Firing"); // prints Firing before constructor runs
    }
    public FreeFire(String Gun){ // constructor taking Gun name paramter
        System.out.println("Lets Fire "+ Gun); // prints which gun is firing
    }

    public static void main(String [] args ) { // main method entry point
        System.out.println("this is the free fire"); // prints game intro message

        FreeFire f1 = new FreeFire("MP40"); // creating first objct with MP40
        FreeFire f2 = new FreeFire("SCAR"); // creating second object with SCAR
        FreeFire f3 = new FreeFire("M4A1"); // creating third object with M4A1
        FreeFire f4 = new FreeFire("AK-47"); // creating fourth object with AK-47

    }
}

/*
 * This programe compares execution order of static block, instance block, and constructor.
 * Static block runs only one time at the start before main even begins.
 * Every time we make a FreeFire object, the instance block runs first and then constructor.
 * Since 4 objects are created in main, "Firing" and "Lets Fire ..." print 4 times.
 */
