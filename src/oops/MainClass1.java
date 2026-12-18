package oops; // package declaration

public class MainClass1 { // parent class storing student info
    int age ; // student age
    int marks ; // student marks
    String name ; // student name
    int grade; // student grade
    public MainClass1(int age, int marks , String name ,int grade ){ // parent constructor
        this.age=age; // setting age
        this.marks=marks ; // setting marks
        this.name=name; // setting name
        this.grade=grade; // setting grade
        System.out.println("This line is from Constructor 1"); // printing constructor text
        System.out.println(age + " " + marks + " " + name + " " + grade ); // printing all student details
    }
    public void Over(){ // parent method to test overriding
        System.out.println("I am creating this for const Overriding 2"); // parent message
    }
    public void Showgrade(){ // parent method to print grade
        System.out.println("printing the grade of studeents " + grade); // printing grade
    }
}
interface Magic2{ // interface with 3 default methods
    default void run(){ // first defult method
        System.out.println("This line is from Interface 3"); // prints line 3
    }
    default void run1() { // second default method
        System.out.println("Second method of Interface 4"); // prints line 4
    }
    default void run2(){ // third default method
        System.out.println("third para in interface with third method " ); // prints third method text
    }
}


class Subclass1  extends MainClass1 implements Magic2 { // child class extending parent and implementing interface

    public Subclass1(int age,int marks ,String name , int grade ){ // child constructor
        super(age,marks ,name ,grade); // passing values to MainClass1 constructor

    }
    public static void main(String []args){ // main method where program starts

        System.out.println("--------this is line is from main method----------"); // heading message


        Subclass1 done  = new Subclass1 (21,89,"Ruturaj 👻☠️",86) ; // creating child object done
    done.run(); // calling overridden run()
    done.run1 (); // calling interface default run1() directly
    done.Over(); // calling overridden Over()
    done.Showgrade(); // calling overridden Showgrade()
    done.run2(); // calling overridden run2()
    }
    @Override // overriding run from Magic2 interface
    public void run(){
        System.out.println("printing method  Oveerridding  5"); // child's print statment
        Magic2.super.run(); // calling original run() from Magic2 interface

    }
    @Override // overriding Over from MainClass1
    public void Over(){
        System.out.println("this is printing the const Overridding 6"); // child message
        super.Over(); // calling parent class Over() method

    }
    @Override // overriding run2 from Magic2
    public void run2(){
        System.out.println("override in the interface 2nd time"); // child message
        Magic2.super.run2(); // calling Magic2's original run2()
    }
    @Override // overriding Showgrade from MainClass1
    public void Showgrade(){
        System.out.println("override in const  2nd time"); // child message
        super.Showgrade(); // calling parent's Showgrade()
    }
}

/*
 * Summary: This file shows inheritance + interface implementation + calling parent/interface methods via super.
 * MainClass1 has a constructor and two methods, while Magic2 interface gives three default methods.
 * Subclass1 extends MainClass1 and implements Magic2, overriding methods and calling originals with super.
 * Notice how InterfaceName.super.method() is used to call an interface's default method inside an override.
 */