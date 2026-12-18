package ClassObj; // package for class and object examples
import java.util.Scanner; // importing Scanner to read user input
public class Shop { // Shop class representing product and bill details
    int productId; // stores numeric id of product
    String productName; // strng to store product name
    float productPrize; // stores price of single item
    int  quantity; // stores how many items bought
    String feedBack; // stores customer feedback message
    int calculate; // extra integer field
    // method that prints the complete bill
    public void printBill(){

        System.out.println("The product id = " + productId); // prints product id
        System.out.println("The product name is = " + productName); // prints product name
        System.out.println("The product prize = " + productPrize); // prints item price
        System.out.println("The quantity is " + quantity); // prints item quantity
        System.out.println("The user feedback : " + feedBack); // prints user feedback
        // calulating total amount by multiplying price and quantity, then printing it
        System.out.println("Your grand total is : " + (productPrize * quantity)  + "  \nThank You..!\nVisit Agin...😊");
    }
}
class Bill { // driver class with main method
    public  static void main(String [] args ){ // execution starts here
        Shop mart = new Shop (); // creating Shop object called mart
        Scanner Scan = new Scanner(System.in); // creating Scanner object for keyboard input
        System.out.println("Please enter  your feedback..! Have a good Day 🤩"); // asking user for feedback
        mart.feedBack = Scan.nextLine(); // reading full line of feedback from user
        System.out.println("Here is your bill..."); // bill header message
        mart.productName = "BrownBread"; // setting product name
        mart.productId = 101; // setting product id
        mart.productPrize = 69.33f; // setting product price
        mart.quantity = 10 ; // setting quantity to 10
        mart.printBill(); // calling printBill method to display bill
    }
}

/*
 * Summary: This program simulates a simple shop billing system using classes and Scanner.
 * The Shop class holds product details, customer feedback, and a printBill() method.
 * In Bill's main method, a Shop object is made, feedback is taken from the user, and product values are set.
 * Calling printBill() prints all product info, the feedback, and the calculated grand total.
 */