package Practice; // package declaration for Practice folder

public class BankAccount { // class representing a simple bank account

   // private fields so nobody can directly change them from outside
   private  String accountHolder ; // stores account holder name
    private String accontNumber ; // stores account number
    private double balance ; // stores current money balance



    // constructer runs when we make a new BankAccount object
    public BankAccount (String accontNumber , String accountHolder ){
        this.accontNumber =accontNumber ; // setting object account number
        this. accountHolder = accountHolder ; // setting object holder name
        this.balance = 0.0d; // starting balance as 0.0
        System.out.println(accountHolder +  " | | | "+ accontNumber); // printing holder name and number
    }
    // getter methd to read account number
    public String  getAccountNumber (){
        return accontNumber ; // giving back the account number
    }

    // getter to read account holder name
    public String getAccountHolder() {
        return accountHolder; // returns the name
    }

    // getter to check current balance
    public double getBalance () {
        return balance ; // returns current balance
    }

    // setter to update account holder name
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder ; // updating the name field
    }


// method to add money to the account
public void deposit (double amount ){
        if (amount  <=  0 ){ // checking if deposit amount is 0 or negative

            System.out.println("Invalid deposit Ammount  "); // showing error msg for bad amount
        }else {
            balance = balance + amount ; // adding money to balance
            System.out.println("Your Ammount is Succefully deposited  : " + balance ); // printing updated balance
    }

}
// method to take money out of account
public void withdrawl (double amount ) {
        if (amount >= 0 && amount <= balance  ){ // checking if amount is valid and enough balance is there
            balance = amount - balance ; // subtracting to update balance (note: order is amount - balance here)
            System.out.println("successfullt withdrawl | Your balance is :  " + balance); // showing withdrawal msg
        }else if ( amount > balance ){ // if user asks for more money than balance
            System.out.println("You are entering the invalid ammount "); // printing invalid amount message
        }else {
            System.out.println(" invalid !!! "); // fallback for negative amount
        }
}
public static  void main (String[] args) { // main method to run the program
        BankAccount b1 = new BankAccount("1212","Ganesh" ) ; // creating a BankAccount object b1

        b1.deposit(10000.0d); // calling deposit to add 10000
        b1.withdrawl(100); // calling withdrawl to take out 100
        b1.getBalance(); // calling getBalance method
}
}
/*
 * This file covers creating a BankAccount class with private data and getters/setters.
 * It uses a constructer to set the account number, name, and starting balance.
 * There are deposit and withdrawl methods with if-else checks for valid amounts.
 * In main, we create an account object and test deposit, withdrawl, and getBalance.
 */
