package Chaining; // package name

public class ConstC1 { // class showing basic constructor chaining
    String name ; // variable for name
    int age ; // variable for age
    public ConstC1 ( ){ // default constructor
        this("Rutu", 19); // calling parameterized constructor with name and age
    }
    public ConstC1 (String name ,int age) { // constructor with two parameters
        this.name = name; // "Ruturaj\n"; // saving name into object variable
        this.age = age ; // saving age into object variable
        System.out.println(name + age); // printing name and age joined together
    }

    static void main() { // main method (note: missing public and args here)
        ConstC1 c = new ConstC1(); // making object of ConstC1
    }

}

/*
 * Study Note Summary:
 * A short program to test constructor chaining using this("Rutu", 19).
 * The default constructor forwards values to the 2-arg constrctor so we don't repeat code.
 * Inside the second constructor, it saves the fields and prints name and age.
 */
