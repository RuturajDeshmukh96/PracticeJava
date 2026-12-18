package Practice; // putting this file inside Practice package

class OvweR { // parent class
    public void Run(){ // method in parent class
        System.out.println("Thee parent class is here "); // prints parent class message

    }
}
class Son extends OvweR { // child class inheriting from OvweR
     @Override // marks that we are overriding parent method
    public void Run(){ // same methd name in child class to change behaviour
        System.out.println("the child class make changes in the parent class"); // prints child class message
    }
}
class Final { // class with main method to run code
    public static void main (String [ ] args ){ // main method where program starts

        Son obj = new Son (); // making objct of Son class
        obj.Run(); // calling Run method of child class
    }
}

/*
 * This file covers method overriding in Java inheritance.
 * The Son class extends OvweR and replaces the Run method with its own message.
 * In main, we create a Son object and call Run, so the child version runs.
 * This shows how a child class can give its own version of a parent method.
 */

