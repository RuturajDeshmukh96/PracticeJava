package All_Statics; // package for practicing static keyword features

public class Boss { // main Boss class

    static String  Run= "Ruturaj deshmukh"; // static string variable shared by the whole class


    // static method taking two int paramter values and returning their sum
    public static int Fast(int a , int b ) {
        System.out.println("static method with the parameter " + (a + b)); // prints sum of a and b
        return a + b; // returns addition result
    }
    public static void main(String [] raj){ // main method with command line args array named raj

  System.out.println("thiss is printing command line arguments "); // heading before loop
        // enhanced for loop goes through each command line argument
        for (String jdk: raj ){
            System.out.println(jdk); // prints one argument per line
        }

        System.out.println("this is printing the static main method"); // message from main

       System.out.println( Fast(22,60)); // calling Fast directly and printing returned sum
       int result = Fast(90,90); // calling Fast again and storing answer in result
       System.out.println(result); // printing stored result

        System.out.println("below output is from instance block"); // message before object creation
        Boss obj = new Boss(); // creating Boss object so instance block runs
    }
    // static block exicutes automatically once when class loads, even before main
    static {
        System.out.println("this is printing the static block"); // prints static block message

    }

    // instance block runs whenever a new Boss object is created
    {
        System.out.println("this is printting the instance block in java "); // prints instance block message
    }
}

/*
 * Summary: This program puts together static variables, static methods, static blocks, and instance blocks.
 * When the program starts, the static block runs first before main(), then main prints any command line args.
 * It calls the static Fast() method twice to add numbers without needing an object.
 * Finally, creating a Boss object triggers the instance block to run and print its message.
 */

