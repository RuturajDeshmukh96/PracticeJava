package Practice; // Practice package
import java.util.Scanner; // importing Scanner for keyboard input
public class StudDetails { // blueprint class holding student data fields
    int id ; // integer field for student id
    int age ; // integer field for age
    int roll; // integer field for roll number
    int marks ; // integer field for marks
    float percentage; // decimal field for percentage
    float fees; // decimal field for fees
    String collage_name; // text field for college name
    String  your_name ; // text field for student name
    String hostel_name ; // text field for hostel name
    boolean feepaid; // true or false field for fee status
    String opinion ; // text field to store student opinion
    public void printdetails(){ // method to print selected summary details
        System.out.println("this is printing the imp  details only"); // heading for summary
        System.out.println("name " + your_name); // prints student name
        System.out.println("collage name "+ collage_name); // prints college name
        System.out.println("fees are paid or not "+feepaid); // prints fee paid status
    }
}
class Information{ // separate class containing main method
    public static void main(String [] args){ // program execution starts here

        StudDetails Stud = new StudDetails(); // creating StudDetails object named Stud
        Stud.id = 01; // setting id value on object
        Stud.age = 22; // setting age value
        Stud.roll = 33; // setting roll number
        Stud.marks= 99; // setting marks value
        Stud.percentage= 89.99f; // setting float percentage with f suffix
        Stud.fees = 54000; // setting fees amount
        Stud.collage_name = "Sveri"; // setting college name string
        Stud.your_name = "Ruturaj"; // setting student name string
        Stud.hostel_name = "boys -> 2"; // setting hostel string
        Stud.feepaid = true ; // setting boolean feepaid to true
        System.out.println("The id of this stud is :  " +Stud.id); // printing id
        System.out.println("The age of this stud is :  "+Stud.age); // printing age
        System.out.println("The roll no of this stud is :  "+Stud.roll); // printing roll
        System.out.println("The marks of this stud is :  "+Stud.marks); // printing marks
        System.out.println("The percentage of this stud is :  "+Stud.percentage); // printing percentage
        System.out.println("The fees of this stud is :  "+Stud.fees); // printing fees
        System.out.println("The collage name of this stud is :  "+Stud.collage_name); // printing college name
        System.out.println("The your name of this stud is :  "+Stud.your_name); // printing name
        System.out.println("The fees are paid  of this stud is :  "+Stud.feepaid); // printing fee status
        System.out.println("The hostel_name of this stud is :  "+Stud.hostel_name); // printing hostel name
        System.out.println("Enter stud opinion here "); // asking user to type opinion
        Scanner scan = new Scanner(System.in); // making Scanner object for reading text
        Stud.opinion = scan.nextLine(); // reading full line of opinion from user
        System.out.println("The student says :  "+Stud.opinion); // printing user opinion
        Stud.printdetails(); // calling printdetails method on Stud object
        scan.close(); // closing scanner after use
    }
}

/*
 * This programe practices classes, objects, and different data type varibles.
 * StudDetails holds fields like int, float, String, and boolean plus a printdetails() method.
 * Inside Information's main method, we create an object, fill all fields, and print them.
 * It also reads a line of opinion from the user with Scanner before calling printdetails().
 */
