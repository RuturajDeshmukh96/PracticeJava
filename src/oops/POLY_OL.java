package oops; // package oops


public class POLY_OL { // parent class showing method overloading
    String name; // stores student name
    int age; // stores age
    float marks; // stores marks
     String Collagename ; // stores college name

    public void Print(String name) { // Print method taking String paramter
        System.out.println(name); // prints name
    }

    public void Print(int age) { // overloaded Print method taking int
        System.out.println(age); // prints age

    }

    public void Print(Float marks) { // overloaded Print method taking Float wrapper
        System.out.println(marks); // prints marks
    }
    public void Danger (String Collagename ){ // method in parent class that gets overridden below
        System.out.println(Collagename); // prints college name
    }
}
 class Do extends POLY_OL { // child class extending POLY_OL
     @Override // overriding Danger method from parent
     public void  Danger (String Collagename ){
         System.out.println("MIT"); // always prints MIT instead of Collagename
         // return this ;
     }
    public static void main(String[]args ) { // main method starts execution

        POLY_OL p1 = new Do(); // parent reference pointing to child Do object
      //  POLY_OL p1 = new ();
        p1 . age = 21 ; // setting age
        p1 . name ="Ruturaj"; // setting name
        p1. marks = 89.0f; // setting marks
        p1.Collagename = "Sveri"; // setting Collagename
        p1.Print(p1.name ); // calls Print(String)
        p1.Print(p1.marks); // calls Print(Float)
        p1.Print(p1.age); // calls Print(int)
        p1.Danger(p1.Collagename); // calls overridden Danger() from child class Do
      //  p1.Danger(p1.Collagename);

    }

}
// Polymorphism
// overloading
// same method name with diff diff parameter ;
// it is compile  time

/*
 * Summary: This file covers method overloading and method overriding in Java polymorphism.
 * POLY_OL defines three Print() methods with the same name but different parameter types.
 * Child class Do extends POLY_OL and overrides the Danger() method to print "MIT".
 * In main, p1 is a POLY_OL reference to a Do objct, calling all Print methods and the overridden Danger.
 */