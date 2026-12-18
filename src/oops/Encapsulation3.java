package oops; // package oops

public class Encapsulation3 { // class with private account fields and getters/setters
    public String getHolder() { // getter to return Holder name
        return Holder; // returns Holder
    }

    public void setHolder(String holder) { // setter to update Holder name
        Holder = holder; // assigning paramter to Holder
    }

    private String Holder ; // private variable for account holder name

    public int getAccount() { // getter to return Account number
        return Account; // returns Account
    }

    public void setAccount(int account) { // setter to update Account number
        Account = account; // setting Account value
    }

    private int Account ; // private variable for account number
    public Encapsulation3(String Holder , int Account ){ // constructor taking holder and account no

        this.Holder=Holder ; // storing Holder
        this.Account = Account ; // storing Account
        System.out.println(" This line is from the Constructor "); // prints when object is created

    }
    public static void main(String [] args ){ // main method starts program
        Encapsulation3 p1 = new Encapsulation3("Ruturaj " , 9812); // making p1 object with constructor
        System.out.println("The account holder name " + p1.getHolder()); // reading Holder using getter
        System.out.println(" The Account no. is " + p1.Account); // reading private Account directly since main is in same class
    }
}

/*
 * Summary: Practice file for private fields, getters/setters and constructor in one class.
 * Holder and Account are private, with get/set methods and a constructor to set initial values.
 * Inside main, p1 is created using the constructor, which prints a line right away.
 * Then it prints the holder name via getHolder() and the account number directly inside the same class.
 */
