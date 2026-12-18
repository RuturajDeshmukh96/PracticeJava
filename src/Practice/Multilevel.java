package Practice; // package declaration

public class Multilevel { // top parent class Multilevel
    public void Base() { // method inside base class
        System.out.println("the base class"); // printing base class text
    }
}
// first chld class extending Multilevel
class One extends Multilevel {
    public void one1 () { // method inside One
        System.out.println("this is the 1st child "); // printing 1st child text
    }
}
// second chld class extending One (grandchild of Multilevel)
class Two extends One {
    public void two1 () { // method inside Two
    System.out.println("this is 2nd child "); // printing 2nd child text
}
public static void main(String [ ] args ){ // main method starts program
        Two p1 = new Two(); // creating object of the lowest child class Two
        p1.Base(); // calling Base() from grandparent Multilevel
        p1.one1(); // calling one1() from parent One
        p1.two1(); // calling two1() from Two itself
}
}
/*
 * This file shows multilevel inheretance like a grandparent -> parent -> chld chain.
 * Class One extends Multilevel, and class Two extends One.
 * Because of this chain, an object of Two can call methods from all three classes.
 * In main, we create one Two object p1 and call Base(), one1(), and two1().
 */