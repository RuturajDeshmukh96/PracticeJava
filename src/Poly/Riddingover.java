package Poly; // package name

class Riddingover { // parent class
    public void Rutu(){ // method inside parent class
        System.out.println("this is printing the parent class"); // prints parent message
    }
}
class son extends Riddingover { // child class son extending Riddingover
    @Override // marks that Rutu() overrides the parent method
    public void Rutu(){ // new implementation of Rutu() in child class
        System.out.println("this is printing the child class which overrides the parent class"); // prints child message

    }
}
 class Final { // separate class holding the main method
    public static void main (String [] raje ){ // main method to run the code

        son obj = new son (); // creating object of son class
        obj.Rutu(); // calling Rutu() methd which exicutes son's version
     }
 }

/*
 * Summary: This program covers method overriding with a separate runner class called Final.
 * Class son inherits from Riddingover and overrides the Rutu() method using @Override.
 * In Final's main method, a son object is created and Rutu() is called on it.
 * Because the object is of type son, the child class version runs instead of the parent one.
 */