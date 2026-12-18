package Chaining; // package folder name where this file is saved

public class Chaain { // main class for constructor chaining example
    String name ; // varible to store student name
    int age ; // variable to store student age
    float  score ; // variable to store student marks
    public Chaain (){ // default constructor with no parameters
        this ("Ruturaj : ",89.00f , 22); // calling the parameterized constrctor using this()
        System.out.println("This is printing from the default constructor  : " ); // prints message after parameterized constructor finishes
    }

    public Chaain (String name, float  score , int age ){ // constructor taking 3 inputs
        this . name = name ; // storing passed name into object variable
        this.score = score  ; // storing passed score into object variable
        this . age = age ; // storing passed age into object variable
        System.out.println("|| The name of Stud is : " + name + " || The score of stud : || " + score ); // printing student name and score

    }
    public static void main(String [] args ) { // main method where program starts
        Chaain c= new  Chaain () ; // creating objct which runs default constructor first




    }
    }

/*
 * Study Note Summary:
 * This programe shows the consept of constructor chaining in Java.
 * When we make an object using the default constructor, it calls the
 * parameterized constructor first using this(), sets the student details,
 * and then prints both messages in order.
 */

