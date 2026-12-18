package inheritance; // package declaration

public class Multy1 { // empty public class matching file name

}
interface  One3 { // first parent interface
    void one  (); // abstract method one()

    default void one1 (){ // default method with body in One3
    System.out.println("thiis is the parent interaface no-1"); // prints interface 1 message
}
}
interface Two3 { // second parent interface
    void one (); // abstract method one() (same signature as One3)
    default void two1 (){ // default method with body in Two3
        System.out.println("thiis is the parent interaface no-2"); // prints interface 2 message
    }
}
class Boom implements One3 , Two3 { // Boom class implements both One3 and Two3
    @Override // writing body for abstract one() method
    public void one (){ // method implementation
        System.out.println("this is the  overridng the  parent 1 & 2 "); // printing message
    }
    public static void main(String [] args ){ // main method starts program
        Boom b =  new  Boom (); // creating Boom object

        b.one1(); // calling default method from One3
        b.two1(); // calling defult method from Two3
        b.one(); // calling overridden one() method
    }
}

/*
 * Study Note Summary:
 * This file shows multiple inheritance using interfaces One3 and Two3 with default methods.
 * Class Boom implements both interfaces and gives one body for the abstract one() method.
 * In main, the Boom object calls both default methods (one1, two1) and the overridden one().
 */