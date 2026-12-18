package Scenario_Based; // package name

public class Pay { // parent class Pay

    public void BillingPay(){ // parent method for cash payment
        System.out.println("the cash payment is done of rs. 20000"); // prints cash payment message
    }
}
class Bill extends Pay { // child class Bill inheriting Pay

    @Override // tells Java this method replaces parent BillingPay

    public void BillingPay() { // overridden method in Bill class
        System.out.println("The online payment is done of rs 20000"); // prints online payment message
    }
}
    class Run { // class Run with main method

    public static void main (String [] args ) { // program starts from main

        Bill obj = new Bill (); // creating object of child Bill class
        obj.BillingPay(); // calls BillingPay of Bill class
    }
    }

/*
 * Summary: This file shows method overriding with a billing example.
 * Class Bill extends Pay and changes how BillingPay works.
 * When we make a Bill objct and call BillingPay,
 * the online payment mesage prints instead of cash payment.
 */


