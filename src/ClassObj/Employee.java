package ClassObj; // package for class and object practice

import java.net.StandardSocketOptions; // unused import kept as is
import java.sql.SQLOutput; // unused import kept as is

public class Employee { // Employee class acting as a blueprint for employee objects
    int id ; // varible to hold employee id number
    String name ; // variable to hold employee name
    float salary ; // variable to hold employee salary

    // methd to print details of first employee
    public void employeedata(){
        System.out.println("The name of the employee1 is : " + name ); // prints employee name
        System.out.println("The working id of this emp1 is : "+ id); // prints employee id
        System.out.println("The salary of this emp1 is : " + salary); // prints employee salary
        System.out.println("Now the emp no. 2 ------"); // separator line before second employee
    }
    // method to print details of second employee
    public void empdata (){
        System.out.println("The name of emp2 is : "+ name); // prints second employee name
        System.out.println("The working id of this emp2 is : "+ id); // prints second employee id
        System.out.println("The salary of this emp2 is : " + salary); // prints second employee salary
    }


}
class EmployeeData{ // separate class holding main method
    public static void main (String [] args ){ // program starts from main
        Employee akash = new Employee(); // creating first Employee object named akash
        Employee rushi = new Employee(); // creating second Employee object named rushi
        rushi.name="Rushikesh:"; // setting name for rushi object
        rushi.id= 22; // setting id for rushi
        rushi.salary = 50000.0f; // setting float salary for rushi
        akash.name = "Akash:"; // setting name for akash object
        akash.id = 10; // setting id for akash
        akash.salary = 49000.0f; // setting float salary for akash
        akash.employeedata(); // calling employeedata on akash object
        rushi.empdata(); // calling empdata on rushi object

    }
}

/*
 * Summary: This program practices creating a class and making multiple objects from it.
 * The Employee class has fields for id, name, and salary, plus two methods to print them.
 * Inside EmployeeData's main method, two objects (akash and rushi) are created with their own data.
 * Calling each object's print method displays their separate employee details on screen.
 */
