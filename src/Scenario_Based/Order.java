package Scenario_Based; // package name

public class Order { // class representing an order
int orderId ; // variable to store order id
String productName ; // variable for product name
double totalPrize ; // variable for total price
String orderStatus ; // variable to store order status

Order (int orderId , String productName , double totalPrize , String orderStatus){ // parameterized constructor to set all values
    this . orderId = orderId ; // assigning orderId to current object
    this.productName = productName ; // assigning productName
    this. totalPrize = totalPrize ; // assigning totalPrize
    this . orderStatus = orderStatus ; // assigning orderStatus
}
public Order (Order old ) { // copy constructor taking another Order object
    this.productName = old.productName; // copying product name from old order
    this.totalPrize = old.totalPrize; // copying price from old order
    this.orderStatus = "Pending "; // setting new status as Pending
    this.orderId = 9999; // giving a new default orderId
}
public void show () { // method to display order details

    System.out.println(productName+ totalPrize + orderStatus + orderId); // prints all order fields together
}
public static void main (String[] args){ // main method to test constructors
    Order o  = new Order(1000,"TOFO",500.0d,"failes"); // creating first order object
    System.out.println("old order"); // printing label for old order
    o.show(); // showing first order details
    Order o1 = new Order( o); // creating second order by copying first one
    System.out.println("New order"); // printing label for new order
    o1.show(); // showing copied order details
}


}

/*
 * Summary: This program teaches how a copy constructor works in Java.
 * First Order object is made using normal parameterized constructor.
 * Then a second Order object copies product and price from the old one
 * while changing status and id to new values, becuase its a new retry.
 */
