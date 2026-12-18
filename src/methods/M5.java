package methods; // belongs to methods package
import java.util.*; // importing java.util package so we can use Scanner
public class M5 { // public class M5

    public static void main(String[] args) { // main method where program runs

//        boidata();
        M5 obj = new M5(); // creating an object of M5 to call non-static hi() method
        obj.hi("Hello",69); // calling hi() and passing String and int arguments
    }
        public static void boidata( ) { // static method to take user name from keyboard


            Scanner sc = new Scanner(System.in); // creating Scanner object for keyboard input
            System.out.println("Enter Your Name Here:"); // asking user to type their name
            String name = sc.nextLine(); // reading full line typed by user into strng varible
            System.out.println("  "); // printing blank space line
            System.out.println("Your Good Name Is  :--> "); // label before printing name
            System.out.println("  "); // another blank line
            System.out.println(name); // printing the name entered by user
        }
        public void hi(String greet,int money){ // non-static method taking greeting text and number

        System.out.println(greet+" "+money); // printing greeting and money together with a space
        }
    }

/*
 * Summary: This programe shows both a Scanner input method and a parameterized non-static method.
 * Inside main, an M5 object is created to call hi("Hello", 69) which prints the greeting and number.
 * There is also a static boidata() method using Scanner to read a name, though its call is commented out.
 * It helps practice writing methods, passing values, and taking user input with Scanner.
 */

