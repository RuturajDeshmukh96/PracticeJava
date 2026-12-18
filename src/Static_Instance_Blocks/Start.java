package Static_Instance_Blocks; // package declaration

public class Start { // class Start defined here
    static { // static block runs before main when class loads
        System.out.println("static block : The theatre is opened "); // prints theatre opened once
        // static  block is here & it runs only once when object is created
    }
    { // instance block runs before constructor for every new object
        System.out.println("instance block : The show is on - the curtons are opened  "); // prints curtains opened
        // this is the instance block which dont need to create any method
        // it is run evrytime when object crating
    }
    public Start(String Moviename ){ // constructor taking movie name paramter
        System.out.println("Constructor-1 : The movie is start : - " + Moviename); // prints movie name
    }
    public static void main (String [] args ) { // main method starts execution

   System.out.println("MainMethod - The tickets booking is open "); // prints booking message
          Start  show1 = new  Start ("Pushpa"); // creating show1 object with Pushpa
          Start show2 = new Start ("kantara"); // creating show2 objct with kantara
          Start show3 = new Start("don"); // creating show3 object with don

    }
}

/*
 * This programe models a movie theatre to show static vs instance blocks and constructors.
 * The static block prints once at startup, followed by the main method print line.
 * Each of the three Start objects triggers the instance block first, then the constructor.
 * That means curtains open before each movie starts, three times in total.
 */
