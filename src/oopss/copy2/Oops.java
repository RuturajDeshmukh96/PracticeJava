package oopss.copy2; // package for basic OOP bank balance practice

public class Oops { // class representing a simple bank account
	int newdeposit ; // variable to store deposit amount
	private double bankbalance ; // private variable to protect bank balnce from direct outside access
	// method to set starting values for balance and deposit
	public void setvalues () {
		bankbalance = 0 ; // starting balance is 0
		newdeposit = 100; // deposit amount set to 100
	}
	// method calulating updated bank balance after adding deposit
	public void  addbalance (){
		// this.bankbalance = bankbalance ; 
		bankbalance  = bankbalance + newdeposit ; // adding newdeposit into bankbalance
		System.out.println(bankbalance); // printing new bank balance
	}
public static void main (String [ ] args ) { // main method starts execution
	Oops r = new Oops (); // creating Oops object r
r.setvalues (); // setting initial values
r.addbalance(); // adding deposit and printing updated balance
}
}

/*
 * Summary: This program is a tiny OOP example of updating a private bank balance through methods.
 * The Oops class keeps bankbalance private and stores newdeposit as an int field.
 * Calling setvalues() sets bankbalance to 0 and newdeposit to 100.
 * Then addbalance() adds the deposit to the balance and prints 100.0 on the screen.
 */
