package Practice; // package declaration for Practice folder
public class EX_01 { // parent class EX_01 starts here
    String name ; // variable to store student name
    int age ; // variable to store student age
    float marks ; // variable to store student marks
    // constructor to set name, age and marks when object is made
    EX_01 (String name , int age , float marks) {
        this.name = name; // setting object's name
        this.age = age; // setting object's age
        this.marks = marks; // setting object's marks
    }
        // method to print student details and pass/fail statment
        public void show () {
            System.out.println("|| Name : " + name + "|| Age : " + age + "|| Marks :" + marks); // prints student info
       if (marks > 1055 ){ // checking if marks are greater than 1055
           System.out.println("Student is Pass : " ); // prints pass message
       }else { // runs if marks are not above 1055
           System.out.println("The Stud is Fail_!!! "); // prints fail message
       }
    }}
 // child class EX_001 inhereting from EX_01
 class EX_001 extends EX_01 {
     boolean pass; // extra boolean field in child class
     // child constructor calling parent constructor with super
     EX_001(String name, int age, float marks) {
         super(name, age, marks); // passing values up to EX_01 constructor
         this.pass = pass; // assigning pass to itself
     }

     public static void main(String[] args) { // main method starts here
         EX_01 one = new EX_01("Ruturaj", 21, 89.00f); // creating EX_01 object with sample data
         one.show(); // calling show() method to display info
     }

}
/*
 * This file shows a parent class EX_01 and a child class EX_001 inhereting it.
 * EX_01 stores name, age, and marks, and has a show() method with an if-else statment.
 * EX_001 uses super() to call the parent constructor from its own constructor.
 * In main, we make an EX_01 object and call show() to print the result.
 */
