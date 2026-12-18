package Practice; // package declaration

public class Main { // class Main starts here
    public static void main (String [] args ) { // main method starts program

        thor("thunderstorm"); // calling thor with "thunderstorm" strng
        thor("ragnarok"); // reusng thor method with "ragnarok" strng
    }
        // static method accepting a String parameter name
        public static void thor (String name ){

        System.out.println("The Thor is Famous after " +  name); // printing sentence plus passed name
    }
}
/*
 * This simple program shows reusng one static method with different strng inputs.
 * Method thor takes a String parameter named name and prints a line with it.
 * Inside main, thor is called two times: first with "thunderstorm" and then "ragnarok".
 * This avoids writing the same print line twice.
 */
