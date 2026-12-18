package Practice; // package declaration
class OverRide { // parant class OverRide

    public void Run (){ // parent method Run
        System.out.println("this is printing the parent method "); // prints parent text
    }
}

// child class Son1 extending OverRide
class Son1 extends OverRide {
    @Override // tells compiler we are overiding parent Run method

    public void Run() { // child's version of Run method
        System.out.println("this is the son class which is  making the  changes in psrent  "); // prints child's text
    }
}

    class walk { // class with main method
        public static void main(String[] raje) { // main method starts program

            Son1 p1 = new Son1 (); // creating object of child class Son1
                    p1.Run(); // calling Run() executes Son1's overridden version

        }
    }
/*
 * This file shows method overiding between a parant class and a child class.
 * OverRide has a Run() method, and Son1 extends OverRide and replaces Run() with @Override.
 * Inside walk's main, we create a Son1 object p1 and call p1.Run().
 * Because p1 is a Son1 object, Java runs the child's version instead of the parent's.
 */
