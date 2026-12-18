package Dynamic; // package for dynamic method dispatch and inheritance practice

 class Dynamic1 { // parent class with two simple methods

    // first method inside parent class
    public void one() {
        System.out.println("One "); // prints One
    }

    // second method inside parent class
    public void two() {
        System.out.println("two"); // prints two
    }


  // static nested child class using inheritnce from Dynamic1
  static   class Dynamo extends Dynamic1 {
        // child class method three
        public void three() {
            System.out.println("three "); // prints three
        }

        // child class method four
        public void four() {
            System.out.println("four"); // prints four
        }
    }
}
public  class Dj { // public driver class with main method
    public static void main(String[] args) { // main method starts program

        // creating objct of static nested child class Dynamo
        Dynamic1.Dynamo d = new Dynamic1.Dynamo();

        // calling inherited methods one() and two() plus child methods three() and four()
        d.one();    // ✅
        d.two();    // ✅
        d.three();  // ✅
        d.four();   // ✅

    }
}

/*
 * Summary: This program practices static nested classes and inheritance in Java.
 * Dynamic1 holds methods one() and two(), and a static inner class Dynamo extends Dynamic1.
 * Because Dynamo is a child class, it inherits one() and two() and adds three() and four().
 * In main, we make a Dynamo object and call all four methods successfully.
 */
