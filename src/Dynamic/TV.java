package Dynamic; // package for dynamic dispatch consept
class Oldtv { // parent class representing an old TV
    // method only in Oldtv (inherited by Smartv)
    public void old () {
        System.out.println("This is old tv  "); // prints old tv text
    }
    // on methd in Oldtv
    public void on () {
        System.out.println("The old TV is on "); // prints old TV on message
    }
}
class Smartv extends Oldtv { // child class Smartv extending Oldtv
    // method specific to Smartv
    public void smart () {
        System.out.println(" The is smart tv "); // prints smart tv text
    }
    // overriding on() method from Oldtv
    public void on () {
        System.out.println(" The NEW TV is on "); // prints new TV on message
    }
}
public class TV { // public class with main method
    public static void main (String [] arg ){ // program entry point
        Oldtv o = new Smartv() ; // parent reference holding child Smartv object
        o.on(); // runs Smartv's overridden on() method at runtime
        o.old(); // runs inherited old() method from Oldtv
        ((Smartv) o ) .smart (); // casting o to Smartv to call smart()
        ((Oldtv ) o ). on (); // even after casting reference to Oldtv, runtime object is Smartv so Smartv's on() runs
    //   Oldtv s = new Oldtv() ;


    }

}

/*
 * Summary: This program practices runtime polymorphism using Oldtv and Smartv classes.
 * Even though variable o has type Oldtv, it holds a Smartv object in memory.
 * Because of that, calling o.on() or ((Oldtv) o).on() still runs Smartv's version of on().
 * Casting o to (Smartv) lets us call the child-only smart() method as well.
 */


