package Static_Instance_Blocks; // package name

public class Pubg { // class Pubg starts here
    static { // static block runs once at class loading time
       System.out.println("Static 1- The Game name is PUBG") ; // first output line
    }
    { // instance block runs each time new Pubg() is called
        System.out.println("instace 2- enemy is firing "); // prints before constructor
    }
    public Pubg(String bulletfire){ // constructor receives bulletfire string
        System.out.println("constrcutor 3 - the bullet is fired : " + bulletfire); // prints gun info
    }
    public static void main (String [] args ){ // main method runs after static block
        System.out.println("main-method 4 - the game is start  "); // prints main start text



        Pubg p = new Pubg("with mp 40 "); // creating 1st objct triggers instance + constructor
         Pubg p1 = new Pubg("with ak 47"); // creating 2nd object triggers instance + constructor
         Pubg p2 = new Pubg("with m4a1"); // creating 3rd object triggers instance + constructor



    }
}

// what i learn - the static method always run first in the code
// static runs only once
// instance is repeatly call when we call object
// we dont need any method or keyword to write the instance  block
// staic runs before the main method always
// instance runs before the constuctor always

/*
 * Practice program for learning static block, main method, instance block, and constructor order.
 * First the static block prints once when the class loads, then main prints its message.
 * Creating three Pubg objects makes the instance block and constructor run three times in pairs.
 * Notice the study notes above also sum up the exact order Java follows here.
 */