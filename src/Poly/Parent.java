package Poly; // package declaration

class Parent1 { // parent class with a showmessage method

    public void showmessage(){ // original method in parent class
        System.out.println("this the old process"); // prints parent message
    }
}
  class child1 extends Parent1 { // child class inheriting from Parent1

  @Override // tells compiler we are overriding parent method
      public void showmessage(){ // same method name and signature to replace parent behavior
     System.out.println("the old methid is updated by the new chid "); // prints updated child message

 }
public static void main(String [] raj2){ // main method inside child1

     child1 myobj = new child1 (); // creating object of child1 class

     myobj.showmessage(); // calls the overriden method in child1
}
  }

/*
 * Summary: This program explains method overridding consept using a parent and child class.
 * child1 extends Parent1 and writes its own version of showmessage() with @Override.
 * In main, we make a child1 object and call showmessage(), which runs the child version instead of parent.
 * This shows how a subclass can update or change a method inherited from its parent.
 */