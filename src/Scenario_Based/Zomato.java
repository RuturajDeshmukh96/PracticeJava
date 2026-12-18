package Scenario_Based; // package name
import java.util.Scanner ; // importing Scanner to read user input
 class Zomato { // class Zomato with overloaded order methods

    public void order(String thali,int plates ) { // order method taking dish name and plate count
        System.out.println("your"+ " " + thali + " "+"is ready to go please wait for 5 min  "+ " you ordered  " + plates +" "+ "plate"); // prints food order details
    }
    public void order(String colddrink){ // overloaded order method taking only colddrink string
        System.out.println(" And also you ordered "+ " " + colddrink +" " +  "colddrink"); // prints colddrink message
    }

}
 class Delivary  { // class Delivary having main method

    public static void main (String [] Tomato){ // main method starts here

        Zomato order= new Zomato (); // creating Zomato object

        Scanner scan = new Scanner(System.in); // creating Scanner for reading keyboard input
        System.out.println("Welcome to zomato order please..!@ "); // prints welcome message
        String food =scan.next(); // reads food name word from user

        System.out.println("how many plates do you want "); // asks user for plate count
        int count = scan.nextInt(); // reads integer count



        System.out.println("any coldrink you need"); // asks user for colddrink name
        String cold = scan.next(); // reads colddrink string

        order.order(food,count); // calling order with food and count

        order.order(cold); // calling overloaded order with colddrink
    }
}

/*
 * Summary: This programe combines Scanner user input with method overloading.
 * Class Zomato has two order methods: one takes dish and plates,
 * and the other takes only a colddrink strng.
 * Main takes input from user and calls both overloaded methods.
 */