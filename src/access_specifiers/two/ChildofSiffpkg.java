package access_specifiers.two; // this class is in a diffrent package named two

import access_specifiers.one.Parent; // importing Parent class from package one

// extending Parent using inheritnce so we can access protected members
public class ChildofSiffpkg extends Parent{

    static void main() { // main method to run test

        Parent p =  new Parent(); // creating Parent object (cannot call protected m2 from here in different package)
       // p.m1();//cause this is the default method caan be only accessed within  the samempkg class
        ChildofSiffpkg obj = new ChildofSiffpkg(); // creating child class object
//        obj.m1();
        obj.m2(); // calling protected method m2 using child class object, this works
    }

}

/*
 * Summary: This file tests accessing Parent methods from a child class in a different package.
 * ChildofSiffpkg imports and extends Parent from access_specifiers.one.
 * The default method m1() cannot be called here, even on the child object.
 * The protected method m2() works when called using the child class object obj.
 */
