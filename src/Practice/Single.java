package Practice; // Practice package declaration

public class Single { // parent class Single
    public void frist () { // parent class method named frist
        System.out.println(" this is the base clas "); // prints base class message
    }
}
class Done extends Single { // child class Done inheriting Single
    public void Deo(){ // child class own method Deo
    System.out.println(" the  child 1 "); // prints child message
}
public static void main(String [] arsg ){ // main method inside child class
        Done p1 = new Done() ; // creating objct of child class Done
        p1.frist(); // calling parent method using child object
        p1.Deo(); // calling child method using child object
}
}

/*
 * This file shows single inheretance where one child class extends one parent class.
 * Done extends Single, so it gets the frist() method from Single along with its own Deo().
 * Inside main, we create a Done object p1 and call both methods on it.
 * This saves us from rewriting parent methods inside the child class.
 */