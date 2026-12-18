package Poly; // package name for this file

class LoadinOver { // class with overloaded pay methods

    public void pay(long  phonePay) { // first pay method taking a long phone number

        System.out.println("this customer paying the bill using the phonepay number " + phonePay); // prints phonePay payment msg
    }
    public void pay(String TransactionId , String userName  ){ // second pay method taking two String paramters
        System.out.println("the Transactionid of  customer is " + TransactionId  + " and the name of the user is " +  userName ); // prints transaction id and name

    }

    public void pay(int Amount ){ // third pay method taking an int amount
        System.out.println("the amount is payed by customer is " + Amount); // prints paid amount

    }
//    public void pay(String userName){
//        System.out.println(" The customer name is "+ userName );
//    }
}
class Customer { // separate class that has the main method
    public static void main (String [] raj ){ // main method to run the code

        LoadinOver pay = new LoadinOver (); // creating object of LoadinOver class

        pay.pay(9699561545L); // calling pay with long value (L at end means long)
        pay.pay(150000); // calling pay with int value
       // pay.pay("Ruturaj Deshmukh");
        pay.pay("525654545454s","Ruturaj Deshmukh..!"); // calling pay with two strings
    }
}

/*
 * Summary: This file is about method overloding consept in Java using a payment example.
 * The LoadinOver class has multiple pay() methods with same name but different parameter types.
 * Inside Customer main method, Java picks the right pay() method based on what arguments we pass.
 * Overall it shows how one method name can handle different payment inputs cleanly.
 */