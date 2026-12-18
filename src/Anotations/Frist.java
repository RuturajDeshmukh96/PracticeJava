package Anotations; // package for annotation practice files

public class Frist { // public class named Frist
    // instance initializer block, exicutes when an object is created
    {
    System.out.println("This is the end...!"); // printing message from instance block
}
    public static void main(String [ ] args) { // main method starts execution

        Frist f = new Frist(); // creating Frist objct, which triggers the instance block

    }
    }

/*
 * Summary: This small program tests how an instance block works inside a Java class.
 * Inside class Frist, there is an unnamed { ... } block with a print statement.
 * In main, making a new Frist object automatically runs that instance block.
 * No extra method call is needed for the message to appear on the screen.
 */
