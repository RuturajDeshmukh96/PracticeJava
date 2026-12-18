package access_specifiers.one; // package where both Parent and Child classes live

public class Child { // class in the same package as Parent

    static void main() { // main methd to test calling Parent methods
        Parent p = new Parent(); // making a Parent object here
        p.m1(); // calling default method m1, works becuase Child is in the same package
        p.m2(); // calling protected method m2, also works in the same package
    }
}

/*
 * Summary: This program tests calling default and protected methods from another class in the same package.
 * It creates an object of the Parent class inside Child.
 * Both m1() (default access) and m2() (protected access) can be called easily here.
 * That happens because Parent and Child are inside the same access_specifiers.one package.
 */
