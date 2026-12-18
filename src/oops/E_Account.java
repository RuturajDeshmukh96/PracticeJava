package oops; // package oops

public class E_Account { // class holding private account fields

    public String getAccountholder() { // getter for accountholder
        return accountholder; // returns holder name
    }

    public int getGetaccountfolder() { // getter for getaccountfolder number
        return getaccountfolder; // returns account number
    }

    public void setGetaccountfolder(int getaccountfolder) { // setter to update account number
        this.getaccountfolder = getaccountfolder; // saving value into this object
    }

    public void setAccountholder(String accountholder) { // setter to update holder name
        this.accountholder = accountholder; // saving accountholder strng
    }

    private String accountholder; // private varible for account holder name
    private int getaccountfolder; // private variable for account id/folder number


}

class  Bills extends E_Account { // child class extending E_Account

    public static void main (String [ ] args ){ // main method where program runs

        E_Account obj = new E_Account(); // making E_Account object
        obj.getAccountholder(); // calling getter (returns null right now, not printed)
        obj.getGetaccountfolder(); // calling getter (returns 0 right now)


        obj.setAccountholder("Ruturaj "); // setting name using setter method
        obj.setGetaccountfolder(5202563); // setting account number using setter method

    }
}

/*
 * Summary: This file practices getters, setters and simple inheritance with E_Account.
 * E_Account keeps accountholder and getaccountfolder private with get and set methods.
 * Class Bills extends E_Account and contains the main method to test the object.
 * Inside main, it creates an E_Account object and sets values using the setter methods.
 */
