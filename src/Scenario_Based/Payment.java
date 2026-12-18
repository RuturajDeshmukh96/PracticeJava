package Scenario_Based; // package declaration

public class Payment { // class Payment with overloaded Pay methods

    public void Pay (String Co_Number){ // Pay method taking string contact number
        System.out.println("The payment is done using the " + Co_Number); // prints contact number


    }

    public void Pay (long Upi_id){ // Pay method taking long upi id
        System.out.println("the payment is done using the upi id " + Upi_id); // prints upi id

    }

    public void  Pay (String Acc_No ,String IFSC_Code){ // Pay method taking account number and IFSC
        System.out.println("thiss Payment is done using the ACC no and the IFSC code "+ Acc_No +  "  " + IFSC_Code); // prints bank details
    }
}
class Payment_Done { // class to run the payment methods

    public static void main (String [] raj){ // main method starts here

        System.out.println("The Payment is Done Successfully using follwing methods"); // prints heading line

        Payment pay = new Payment (); // creating Payment object

        pay.Pay("8998774466"); // calling Pay with String argument

        pay.Pay(8989898989L); // calling Pay with long argument
        pay.Pay("99655669","5896482"); // calling Pay with two String arguments
    }
}

/*
 * Summary: This file covers method overloading using different payment options.
 * The Payment class has three Pay methods with same name
 * but diffrent inputs: phone string, long UPI id, and account with IFSC.
 * In main, each methd runs cleanly depending on arguments passed.
 */