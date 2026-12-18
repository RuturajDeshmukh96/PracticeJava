package NEW_CHAPTER1; // folder package name

public class Method { // class to learn simple static methods
    public static void main (String [] args ) { // main method runs first

        thor("ironman "); // calling thor method and passing ironman strng
        thor("Avengars"); // calling thor again with another name

    }
        public static void thor (String name ){ // our custom methd taking one String paramter
      System.out.println("Thor Says Hello to " +  name ); // prints greeting with the name
    }
}

/*
This simple file is about creating and calling a static method in Java.
We write a helper method named thor that takes a String parameter called name.
Inside main, we call thor twice with different names to print greetings.
Helps understand how arguments get passed into methods.
*/
