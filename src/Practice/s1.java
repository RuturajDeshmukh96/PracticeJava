package Practice; // Practice package

public class s1 { // class s1
    public static void main(String[] agrs) { // main method starts here

        System.out.printf("Hello"); // printf prints without moving to next line
        System.out.printf("Hello"); // prints right after previous Hello on same line

        System.out.println("hello"); // println prints and moves cursor to next line

        System.out.println("hello"); // prints hello on its own line

        System.out.print("HELLO"); // print also stays on same line without newline
        System.out.print("HELLO"); // printng HELLO right next to previous HELLO

        System.out.println("This is testing of the print keyword :"); // prints final testing line with newline


    }
}

/*
 * This small file tests the diffrent print methods available in Java.
 * System.out.print and printf keep the cursor on the same line after printing.
 * System.out.println adds a line break at the end so the next text starts below.
 * Running this shows how text joins together when println is not used.
 */