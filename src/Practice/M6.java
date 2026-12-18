package Practice; // package declaration

public class M6 { // class M6 starts here

    public static void main (String [] args ) { // main method starts program

        M6 p1 = new M6(); // creating first object p1
        p1.mca(); // callng mca method using p1
        M6 p2 = new M6(); // creating second object p2
        p2.mba(); // callng mba method using p2
        M6 p3 = new M6(); // creating third object p3
        p3.done(); // callng done method using p3


    }

        // non-static method mca
        public void mca(){

        System.out.println(" Non static method no.1 "); // printing text for method 1

    }
    // non-static method mba
    public void mba(){

        System.out.println(" Non static method no.2 "); // printing text for method 2
    }

    // non-static method done
    public void done (){

        System.out.println("this is last non static"); // printing text for last method
    }
}
/*
 * This file shows how non-static methods are called using objcts in Java.
 * Class M6 has three non-static void methods: mca(), mba(), and done().
 * Inside main, we create three separate M6 objcts (p1, p2, p3) for callng each method.
 * Each method prints a short message showing its number.
 */
