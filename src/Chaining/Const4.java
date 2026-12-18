package Chaining; // package folder

public class Const4 { // class for constructor chaining example
    String name ; // student name variable
    int marks ; // student marks variable
    Float score ; // student score using Float wrapper class
    public Const4(){ // no-argument constructor
        this ("Ruturaj_Deshmukh", 21 , 89.0f); // calls 3-parameter constructor

    }
    public Const4(String name , int age , float score ){ // constructor taking name, age, score
        this .name = name ; // setting name variable
        this . marks  = marks ; // assigning marks field to itself here
        this. score = score ; // setting score variable
        System.out.println("The stud name is : " + name + "||  The Stud age is : " + age + "||  The Stud score is : " + score); // printing student details

    }

    public static void main(String[] args) { // main methd starts execution
        Const4 c = new Const4(); // creating object with default constrctor
    }
}

/*
 * Study Note Summary:
 * This file shows constructor chaining from a default constructor to a 3-arg constructor.
 * When new Const4() runs, it passes fixed student info using this(...) to the second constructor.
 * Then it prints the student name, age, and score on the console.
 */
