package Poly; // file belongs to Poly package

 class Parent2 { // parent class

     public void show1(){ // method in parent class
         System.out.println("this is the parent class "); // prints parent text
     }

}

class doly extends Parent2 { // child class doly inheriting from Parent2
     @Override // annotation showing this overrides show1 from Parent2
  public void show1(){ // child version of show1 method
     System.out.println("this is shows that overridding "); // prints child text
  }

  public static void main (String [ ] raj ){ // main method where programe starts
      doly obj = new doly(); // creating objct of child class doly
      obj .show1 (); // calling show1 on doly object (runs child version)
  }
 }// overridding

/*
 * Summary: This file is another short example of method overriding in Java.
 * Class doly extends Parent2 and overrides the show1() method with its own print statement.
 * When main creates a doly object and calls show1(), the child class method runs.
 * Overall it shows runtime polymorphism where the child method replaces the parent one.
 */