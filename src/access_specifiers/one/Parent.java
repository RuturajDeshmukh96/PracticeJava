package access_specifiers.one; // packge name for parent class

public class Parent { // public parent class so other packages can also import it

    // m1 has no access keyword so it is defult (package-private)
    void m1(){

        System.out.println("||this is a default method it can only be accessd within the same package classes"); // prints info about default access
    }

    // m2 is protected so same package and subclasses in other packages can access it
    protected void m2(){

        System.out.println("||this is a protected method it nly can be accessed in the same pkg class"); // prints first protected note
        System.out.println("||if we wan acccess in the diffeerent class we have to import and extend and ose the chiold class own object to call it"); // prints rule for calling protected method from another package
    }

}

/*
 * Summary: This Parent class defines two methods to practice default and protected access.
 * Method m1() has default access, meaning only classes inside access_specifiers.one can call it.
 * Method m2() is protected, so it works in the same package and in child classes from other packages.
 * Both methods just print short study notes about how their access levels behave.
 */
