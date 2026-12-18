package Practice; // package declaration

public class FInaal1 { // parent class mixing final, overloading, getter, and try-catch
    final static int a = 10; // final static constant a, value cannot change
    final static int b = 20; // final static constant b


    // final static method cannot be overridden by child classes
    final static void Done() {
        System.out.println("This is the End "); // prints ending message

    }

    // another final static method that adds constants a and b
    final static void Add() {
        System.out.println(a + b); // prints 30

    }

    private int age; // private field for age
    private String name; // private field for name

    // constructor to set name and age
    public FInaal1(String name, int age) {
        this.name = name; // setting name
        this.age = age; // setting age

    }
    int age1 ; // another age variable
    String name1 ; // another name variable
    // overloaded loading method taking int parameter
    public  void loading (int age1 ){
        System.out.println(age1); // prints age1
    }

    // overloaded loading method taking String parameter
    public  void loading (String name  ){
        System.out.println(name ); // prints name

    }
    // getter for private name
    public String getname() {
        return name; // returns stored name
    }

    // getter for private age
    public int getage() {
        return age; // returns stored age
    }


    // static method testing try-catch-finally block
    public static void test() {
        try { // risky code that might throw error
            final int c = 0; // c is 0
            final int d = 10; // d is 10
            System.out.println(d / c); // dividing by 0 causes ArithmeticException
        } catch (Exception e) { // catches the error so program does not crash
            System.out.println("Something is wrong in the code "); // prints error msg
        } finally { // finally block always exicutes whether error happens or not
            System.out.println("I dont care about fu***ng err I alwyas Run"); // prints always
        }
    }
}
// first interface Duck
interface Duck {
    void duck (); // abstract method to be filled by implementing class
    default void duck1 () { // default method inside interface
        System.out.println("This is interface 1"); // prints message
    }
}

// second interface Chick
interface Chick {
    void chicks (); // abstract method
    default void  chicks1 () { // default method inside second interface
        System.out.println("This is the interface 2"); // prints message
    }
}

    // Dove extends FInaal1 and implements both interfces Chick and Duck
    class Dove extends FInaal1 implements Chick,Duck {
        public int score ; // extra score field for Dove
        // constructor passing name and age to parent and setting score
        public Dove (String name , int age,int score  ) {
            super(name ,age); // calling FInaal1 constructor
            this.score = score ; // setting score

        }

        public static void main(String[] args) { // main method starts here
            Done(); // calling static Done()
            Add(); // calling static Add()
            test(); // calling test() to see try-catch-finally in action
            Dove f1 = new Dove("Ruturaj", 22,96); // making Dove object f1
             f1.chicks(); // calling overridden chicks()
             f1.chicks1(); // calling default method from Chick
            f1.duck(); // calling overridden duck()
            f1.duck1 (); // calling default method from Duck
            f1.loading (25); // calling int version of loading()
            f1.loading ("Rock"); // calling String version of loading()
            System.out.println("The Name is is : " +f1.getname()); // printing name using getter
         System.out.println("The Age is : " +f1.getage()); // printing age using getter
            System.out.println("The Score is : " + f1. score ); // printing score field directly
        }


        @Override // overriding chicks method from Chick interface
        public void chicks (){
            System.out.println("absstract overroddding "); // prints override message

        }
        @Override // overriding duck method from Duck interface
        public void duck() {
            System.out.println("Thiss is  override from the interface 1  "); // prints override message

        }
    }
/*
 * This file combines several Java topics: final variables/methods, overloading, try-catch-finally, and interfces.
 * FInaal1 has final static methods, private fields with getters, overloaded loading() methods, and exception handling.
 * Notice how finally always exicutes even when dividing by zero jumps into catch.
 * Dove extends FInaal1 and implements two interfaces (Chick and Duck) to run everything in main.
 */
