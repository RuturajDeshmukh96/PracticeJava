package Scenario_Based; // package name

class Overloading_demo { // class showing payment overloading

    public void pay(String upi_id) { // pay method using single upi id string
        System.out.println("this is printing the upi id " + upi_id); // prints upi id

    }

    public void pay(long Mobilenumber) { // pay method using long mobile number
        System.out.println("Payment done through the " + Mobilenumber); // prints mobile number used
    }

    public void pay(String acc_no, String Ifsc_code) { // pay method using two strings for bank details
        System.out.println("Payment was done using the acc no and ifsc code " + acc_no +"  " +Ifsc_code); // prints account and ifsc
    }
}
    class Gpay { // Gpay class with main method
        public static void main(String[] raj) { // program starts running here

            Overloading_demo pay = new Overloading_demo (); // creating object of Overloading_demo
            pay.pay(46465645646464L); // calls pay(long) method
            pay.pay("4848645454"); // calls pay(String) method
            pay.pay("45454545","4546845468"); // calls pay(String, String) method


        }
    }

/*
 * Summary: This file shows method overloading with a payment example.
 * Overloading_demo has three pay methods with different paramter types
 * and counts: upi string, long number, or account plus ifsc strng.
 * Gpay main calls all three versions using one object.
 */

