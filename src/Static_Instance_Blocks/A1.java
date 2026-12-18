package Static_Instance_Blocks; // package name for block practice

public class A1 { // class A1 starts here
        static { // static block runs automatically when class loads
            show(); // calling static show method before main runs
        }
        static void show() { // static method can be called without creating object
            System.out.println("Hello from static method"); // prints greeting from static methd
        }
        public static void main(String[] args) { // main method runs after static block
            System.out.println("push"); // prints push inside main
        }

}

/*
 * This file shows how a static block can call a static method before main runs.
 * When the A1 class is loaded by Java, the static block exicutes first.
 * It calls show(), which prints "Hello from static method" right away.
 * After that, main runs and prints "push" as the second line of output.
 */
