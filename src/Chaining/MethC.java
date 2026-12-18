package Chaining; // package folder name

public class MethC { // class practicing method chaining
  int marks ;  String name ; // declaring marks and name variables on one line


    public  MethC done (String name ) { // first method taking a String
     //   String name = "Rock ";
        System.out.println(name ); // prints the name
        return this ; // returns current object so next method can be called
    }


    public MethC done1 (int marks ) { // second method taking int marks
       // int marks = 45 ;
        System.out.println(marks ); // prints the marks
        return this ; // returns current objct
    }
    public MethC done2 (float percentage ){ // third method taking percentage
        System.out.println("Third method chain - percentage : " + percentage ); // prints percentage
        return this ; // returns this object
    }
    public MethC done3 (boolean feepaid ){ // fourth method taking boolean fee status
        System.out.println("fees are paid " + feepaid ); // prints true or false
        return this ; // returns this object
    }

    public static void main(String [] args ){ // main method where execution begins
        MethC c = new MethC (); // creating MethC object
        c. done("Ruturaj").done1(89).done2(91.00f).done3(true); // calling all 4 methods in a chain
    }
}

/*
 * Study Note Summary:
 * Another practice program for method chaining consept in Java.
 * Each method (done, done1, done2, done3) prints one piece of student info
 * and returns 'this', so we can call all four methods one after another on one object.
 */
