package Practice; // package Practice

public class Heirachy { // parant base class
    public void base () { // method in parent class
        System.out.println(" this is the base class "); // prints base class text
    }
}
// first child class extending Heirachy
class One2 extends Heirachy{
    public void one () { // method inside first child
        System.out .println("this is the frist child of Heirachy"); // prints first child msg
    }
}
// second child class also extending Heirachy
class Two2 extends Heirachy{
    public void two ( ) { // method inside second child
        System.out.println("the 2nd child if Heirachy "); // prints second child msg
    }
    public static void main (String [] args ){ // main method starts program
        One2 p1 = new One2 () ; // creating objct of first child One2
        Two2 p2 = new Two2() ; // creating objct of second child Two2
        p1.base(); // calling parent method using One2 object
        p1.one(); // calling One2's own method
        p2.two(); // calling Two2's own method
    }
}
/*
 * This program shows hierarchical inheritance where two child classes share one parant class.
 * Both One2 and Two2 extend Heirachy, so both get access to the base() method.
 * Inside main, we create objcts p1 and p2 for both child classes.
 * Then p1 calls base() and one(), while p2 calls two().
 */