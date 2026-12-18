package inheritance; // package folder

public class Multilevel2 { // grandparent base class
    public void base1() { // method in base class
        System.out.println(" this is the base class of this file"); // prints base class text
    }
}
class One4 extends Multilevel2 { // first child class extending Multilevel2
    public void one3 () { // method in One4 class
        System.out.println("this is the frist class "); // prints first class text
    }
}
class Two4 extends  One4 { // second child class extending One4
    public void two4 (){ // method in Two4 class
        System.out.println("this is second class "); // prints second class text
    }
    public static void main (String [] args ){ // main method starts execution
        Two4 p1 = new Two4() ; // creating object of Two4 class
        p1.base1(); // calling grandparent method
        p1.one3(); // calling parent method
        p1.two4(); // calling own method
    }
}

/*
 * Study Note Summary:
 * Another practice file for multilevel inheritance: Multilevel2 -> One4 -> Two4.
 * Two4 gets access to base1() from Multilevel2 and one3() from One4 automatically.
 * Main makes one Two4 object and runs all three methods one by one.
 */