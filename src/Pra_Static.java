public class Pra_Static { // class to test instance block and static block

    // instance block runs every time an object is created
    {
        System.out.println("This is instance method "); // prints message from instance block
    }

    // static block runs once when the class is loaded into memory
    static {
        System.out.println("This is static method "); // prints message from static block
    }
}
class Done { // another class in same file to practice static counter
     String name ; // variable to store name for each object
     int age ; // variable to store age for each object
     static  int count = 0 ; // static variable shared by all objects to count them
    public Done (String name , int age ){ // constructor taking name and age
        this.name=name ; // setting object name using this keyword
        this . age = age ; // setting object age
        count++; // increasing shared counter by 1 whenever new objct is made
        System.out.println(name ); // printing name
        System.out.println(age ); // printing age
        System.out.println(count); // printing current count
    }
    static void main(String [] srgd ) { // main method where execution begins
        Pra_Static p = new Pra_Static(); // making Pra_Static object so static and instance blocks run
        Done d = new Done("Ruturaj", 14); // creating first Done object
        Done d2 = new Done("rut",23); // creating second Done object
        System.out.println(Done.count); // printing total count using class name
    }
}

/*
 * Summary: This file covers static blocks, instance blocks, constructors, and static variables.
 * When Pra_Static is created, the static block exicutes once first and then the instance block.
 * In the Done class, each new object sets name and age and increases a shared static count.
 * At the end, main prints the total number of Done objects created using Done.count.
 */