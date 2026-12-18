package cyberSucess_javaTraining; // package declaration

// helper class storing employee data
class En_03{
	public String empName ; // public variable anyone can access
	private String empAccno; // private account number for safety
	private int empBalance; // private balance so it stays protected
	
	// setter method to set all 3 employee details together
	public void setValues (String empName,String empAccno,int empBalance) {
		this.empName = empName ; // saving employee name
		this.empAccno =  empAccno; // saving account number
		this.empBalance =empBalance; // saving balance amount
	}
	// getter to return employee name
	public String getempName() {
		return this.empName;
	}
	// getter to return account number
	public String getempAccno() {
		return this.empAccno;
	}
	// getter to return balance
	public int getempBalance() {
		return this.empBalance;
	}
}
// main public class matching file name
public class En_02{
	// main method starts the program
	public static void main (String [] args) {
		En_03 r = new En_03() ; // creating objct of En_03 class
		r.setValues("Ruturaj","001",50000); // setting name, account no and balance
		System.out.println(r.getempName()); // printing employee name
		System.out.println(r.getempAccno()); // printing account no
		System.out.println(r.getempBalance()); // printing balance
		}
	}

/*
 * This programe teaches encapsulation with employee details like name and balance.
 * Sensitive varibles like account number and balance are marked private.
 * We use setValues to fill the data and getter methods to read it safely.
 * Main method creates an En_03 object and prints all three values.
 */

