package oops; // package declaration

public class Encpaul { // class showing private fields with getters and setters
    private String AccountHolder; // private field for holder name
    private int AccountId; // private field for account id


    public Encpaul(String AccountHolder, int AccountId) { // constructor to set both fields
        this.AccountHolder = AccountHolder; // storing AccountHolder
        this.AccountId = AccountId; // storing AccountId
        System.out.println("This is Constructor fom Encapsul Block /class"); // prints message from constructor
    }


    public void setAccountHolder(String newName) { // setter to change holder name
        this.AccountHolder = newName; // updates AccountHolder
    }

    public void setAccountId(int newId) { // setter to change account id
        this.AccountId = newId; // updates AccountId
    }


    public String getAccountHolder() { // getter for AccountHolder
        return AccountHolder; // retun AccountHolder strng
    }

    public int getAccountId() { // getter for AccountId
        return AccountId; // returns AccountId int
    }

    public static void main(String[] args) { // main method starts execution

        Encpaul E = new Encpaul("Ruturaj", 244390); // creating object E using constructor

        System.out.println("Name:" + E.getAccountHolder()); // printing name using getter
        System.out.println("ID: "+ E.getAccountId()); // printing ID using getter
    }
}

/*
 * Summary: Simple example of hiding fields with private keyword and using getters/setters.
 * Encpaul stores AccountHolder and AccountId privately and sets them via its constructor.
 * It provides set and get methods to safely read or update those private values.
 * In main, object E is created and its name and ID are printed using the getter methods.
 */