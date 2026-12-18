package Practice; // package Practice

public class N1 { // class N1 starts here
    public static void main (String [] args ) { // main method starts program

        thor ("Fight"); // callng thor method with "Fight"
        thor ("Do or Die "); // callng thor method again with "Do or Die "
    }
    // static method taking one String paramter
    public static void thor (String name ){
        System.out.println("The Thor is warning for Avengars - :"+ name); // prints warning text with name
    }
}
/*
 * This small file shows how to pass different strings to the same static method.
 * The thor method accepts a String paramter called name.
 * Inside main, we practice callng thor("Fight") and thor("Do or Die ").
 * Each call prints the warning line with whatever text was passed in.
 */
