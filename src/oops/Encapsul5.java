package oops; // package name

public abstract class Encapsul5 { // abstract class with private data (data hiding)
    private String name ; // private name variable
    private int age ; // private age variable
    public Encapsul5(String name ){ // constructor taking name
this. name = name ; // assigning name
this . age = 22; // setting defult age to 22
    }
    public String getname (){ // getter method to read private name
        return name ; // retun name value
    }
    public int  getage () { // getter method to read private age
    return age ; // returning age

    }
    public abstract void   run1(); // abstract method with no body

}
class Run extends  Encapsul5 { // child class extending Encapsul5
    public Run (String name ){ // child constructor
        super(name ); // sending name to parent constructor
    }
public static void main (String [] args ){ // main method where program runs
    Encapsul5 p1 = new Run("Ruturaj "); // making Run object using parent reference
    System.out.println(p1.getage()); // printing age using getter
    System.out.println(p1.getname ()); // printing name using getter
}
@Override // overriding abstract run1 method
    public void run1 () {
    System.out.println("this is the end "); // prints message when run1 is called
}
}

/*
 * Summary: This file mixes data hiding (private fields + getters) with an abstract class.
 * Encapsul5 keeps name and age private, sets age to 22 in its constructor, and gives getter methods.
 * The child class Run passes name to super() and overrides the abstract run1() method.
 * Inside main, we make a Run object and print the age and name via getage() and getname().
 */