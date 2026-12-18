package Practice; // package declaration

public class N3 { // class N3 starts here

    // static methd that takes a strng parameter naw and prints it
    public static void faktaNawSanga(String naw) {
        System.out.println("my name is" + naw ); // joins "my name is" and naw and prints

    }

    public static void main(String[] args) { // main method runs first
        faktaNawSanga("Ramesh"); // calling static method with "Ramesh"
    }
}
/*
 * This beginner file practices writing and calling a simple static methd.
 * The method faktaNawSanga takes a strng input named naw.
 * Inside main, we call faktaNawSanga("Ramesh") directly without making any object.
 * It prints "my name isRamesh" on the console.
 */
