package cyberSucess_javaTraining; // package name

// child class Root inheriting from Run
class Root extends Run {
    float marks; // extra varible only in child class
    
    // child construtor calling parent constructor with super
    Root(String name, int age, float marks) {
        super(name, age); // sends name and age to Run constructor
        this.marks = marks; // sets marks in Root
    }
}

// parent class Run
public class Run {
    // variables shared with child class
    String name;
    int age;
    
    // parent constructor to set name and age
    Run(String name, int age) {
        this.name = name; // setting name
        this.age = age; // setting age
    }
    
    // method to print name and age
    public void show() {
        System.out.println("Name :" + name + " Age :" + age);
    }

    // main method to test inheritance
    public static void main(String[] args) {
        Root r1 = new Root("Ruturaj", 17, 89.0f); // creating child class object
        r1.show(); // calling inherited show() method from parent Run
    }
}

/*
 * This file shows single inheritance and the super() keyword in java.
 * Run is the parent class with name, age, and show() method.
 * Root extends Run, adds marks, and uses super() to call parent constructor.
 * Creating a Root object lets us call show() inherited from Run.
 */