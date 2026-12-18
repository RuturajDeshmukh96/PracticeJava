package Chaining; // package declaration

 public class Chain2 { // class showing constructor chaining with 3 fields
     String name; // variable for storing name
     int age; // variable for storing age
     float score; // variable for storing score
     public Chain2() { // default constructor
         this("Ruturaj", 22, 89.00f); // calls the 3-argument constructor first
         System.out.println("The Frist Constructor "); // runs after the chained constructor finishes
     }
     public Chain2(String name, int age, float score) { // constructor with name, age and score
         this.name = name; // setting class name variable
         this.age = age; // setting class age variable
         this.score = score; // setting class score varible
         System.out.println(" Lets start Constuctor Chaining "); // printng start message
         System.out.println(" The Constructor Chaining is in Working \n" + "It takes name age & score from the default constructor  : " + name + " " + age + " "  + score ); // printing all three values
     }
     public static void main(String[] srgs) { // main method where program begins
         Chain2 w = new Chain2(); // creating object which triggers the default constructor
     }
 }

/*
 * Study Note Summary:
 * This programe explains how one constructor can call another constructor using this().
 * Making a Chain2 object with no arguments passes default values to the 3-arg constructor.
 * Both constructors print their messages so we can see the exact order they run in.
 */


