package CollectionFrameworks; // package declaration
import java.util.HashMap; // importing HashMap class
public class Hash_student { // class representing a student record
    String studname ; // varible for student name
    int studage ; // varible for student age
    float studmarks ; // variable for student marks


    public Hash_student ( String studname , int studage , float studmarks ) { // constructor to set all 3 fields
        this. studname = studname ; // assigning student name
        this.studage = studage ; // assigning student age
        this.studmarks = studmarks  ; // assigning student marks

    }
    public void show (){ // methd to print one student's details
        System.out .println("Name : " + studname + " " +"age : " +  studage +" " + "marks : " + studmarks ); // printing formatted student info
}
}
class db  { // driver class containing main method
    public static void main (String [] args ){ // main method entry point
        HashMap < Integer ,Hash_student > studinfo = new HashMap <> (); // HashMap storing roll number as key and student objct as value

      Hash_student s1 = new Hash_student   ( "Rutu",26,89.0f); // creating student 1
      Hash_student s2 = new Hash_student   ( "Rajesh",26,89.0f); // creating student 2
      Hash_student s3 = new Hash_student   ( "Nagu",26,89.0f); // creating student 3

        studinfo.put(101,s1); // adding roll 101 -> s1
        studinfo.put(102,s2); // adding roll 102 -> s2
        studinfo.put(103,s3); // adding roll 103 -> s3

        studinfo.put(104,new Hash_student("dj",23,20.0f)); // adding roll 104 with new student object

        Hash_student hash = studinfo.get(104); // getting student object for roll no 104
           hash.show(); // calling show() on student 104


        for (Integer rollNo : studinfo.keySet()) { // looping through all roll numbers in map

            System.out.print("Roll no : " + rollNo + " -> "); // printing roll number first


            Hash_student studentData = studinfo.get(rollNo); // fetching matching student object using key


            studentData.show(); // printing student details using show()
        }
    }
    }

/*
 * Main concept: Storing and retrieving student objects in a HashMap.
 * This program maps Integer roll numbers (101-104) to Hash_student objects,
 * looks up roll 104 individually with get(), and then loops through all keys
 * in keySet() to print every student's roll number and full details.
 */
