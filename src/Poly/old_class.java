package Poly; // package declaration

public class old_class { // parent class
    public void showparent() { // method inside parent class
        System.out.println("this is parent properrty "); // prints parent message

    }
}
  class child extends old_class { // child class inheriting from old_class using extends
    public void showmessage (){ // method defined in child class
          System.out.println("this is the child parameter"); // prints child message

      }
      public static void main(String [] raj ){ // main method inside child class

        child obj = new child (); // creating objct of child class
        obj.showmessage(); // calling child class method (could also call showparent() from parent)

      }
}

/*
 * Summary: This file shows basic single inheretance in Java using the extends keyword.
 * old_class acts as the parent class with showparent(), while child extends it and adds showmessage().
 * Inside main, an object of child is created and its showmessage() method is called.
 * Overall it gives a simple starting example of parent-child class structure.
 */
