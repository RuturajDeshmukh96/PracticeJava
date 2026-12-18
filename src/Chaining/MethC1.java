package Chaining ; // package declaration

class Parent1{ // parent class

    static void main() { // main method inside Parent1

        Parent1 obj = new Child1(); // upcasting: Parent1 reference holding Child1 object
    }
        void m1(){ // method m1 in parent class

            System.out.println("Paents meth"); // prints parent message

        }


}

class Child1 extends Parent1{ // Child1 inherits from Parent1

    static void main() { // main method inside Child1
        Child1 obj1 = new Child1(); // creating Child1 object
        obj1.m1(); // calling overridden m1 method
    }
    @Override // tells compiler this method overrides parent m1
    void m1(){ // child version of m1 method
        super.m1(); // calling parent class m1 method first using super
        System.out.println("Childs meth"); // then prints child message
    }

    void m2(){} // empty method m2 in Child1
}

public class MethC1{} // public class matching file name

/*
 * Study Note Summary:
 * This file shows method overriding and calling the parent methd with super.m1().
 * Child1 extends Parent1 and overrides m1(), but first calls super.m1() inside it.
 * Becase of super.m1(), both parent and child messages get printed when obj1.m1() runs.
 */