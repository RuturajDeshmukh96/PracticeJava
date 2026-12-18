package Static_Instance_Blocks; // package name

public class Inst { // class Inst declared here
    { // instance block inside curly braces without static keyword
        System.out.println("printing the instance block"); // runs when object is created
    }
    public static void main(String[] args ){ // main method starts program
        Inst i = new Inst(); // creating Inst objct triggers the instance block
    }} // end of main and class

/*
 * Very simple example of an instance block in Java.
 * An instance block is just curly braces { } directly inside the class body.
 * It does not run until we create an object using the new keyword.
 * When new Inst() runs in main, the block exicutes and prints its message.
 */
