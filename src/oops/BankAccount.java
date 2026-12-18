package oops; // package declaration

abstract class BankAccount { // abstract parent class for bank accounts
    int accno; // account number variable
    String acchold; // account holder name
    private float balance; // private so balance cant be changed directly from outside

    public BankAccount(int accno, String acchold, float balance) { // constructor to set account details
        this.accno = accno; // storing accno
        this.acchold = acchold; // storing holder name
        this.balance = balance; // storing starting balance
    }

    public float getBalance() { // getter method to read private balance
        return balance; // returns current balance value
    }

    public void deposit(float amount) { // method to add money
        balance = balance + amount; // increasing balance
        System.out.println(amount + " Deposited. New Balance: " + balance); // printng updated balance
    }

    public void withdraw(float amount) { // method to take out money
        balance = balance - amount; // subtracting amount from balance
        System.out.println(amount + " Withdrawn. Remaining Balance: " + balance); // showing remaining money
    }

    public abstract void calculateInterest(); // abstract method, every account type calculates its own interest
}

class SavingsAccount extends BankAccount { // savings account inheriting BankAccount

    public SavingsAccount(int accno, String acchold, float balance) { // constructor for savings account
        super(accno, acchold, balance); // passing values to parent constructor
    }

    @Override // changing withdraw behavior for savings account
    public void withdraw(float amount) {
        if ((getBalance() - amount) < 500f) { // checking if balance drops below 500 minimum
            System.out.println("Transaction Failed: Minimum balance of 500 must be maintained."); // error message
        } else { // if enough balance remains
            super.withdraw(amount); // calling parent withdraw method
        }
    }

    @Override // writing body for abstract calculateInterest method
    public void calculateInterest() {
        System.out.println("Savings Interest is 5%: " + (getBalance() * 0.05f)); // calulating 5 percent interest
    }
}

class CurrentAccount extends BankAccount { // current account inheriting BankAccount

    public CurrentAccount(int accno, String acchold, float balance) { // constructor for current account
        super(accno, acchold, balance); // calling parent constructor
    }

    @Override // overriding withdraw for current account rules
    public void withdraw(float amount) {
        if ((getBalance() - amount) < 0f) { // checking if withdrawal makes balance negative
            System.out.println("Transaction Failed: Insufficient Funds."); // not enough money message
        } else { // when balance is enough
            super.withdraw(amount); // calling parent withdraw
        }
    }

    @Override // implementing abstract interest method
    public void calculateInterest() {
        System.out.println("Current Account has 0% interest."); // current account gives zero interest
    }
}

class BankSystem { // main runner class
    public static void main(String[] args) { // main method starts execution
        SavingsAccount myAcc = new SavingsAccount(101, "Rahul", 2000f); // creating a SavingsAccount object

        myAcc.deposit(1000f); // depositing 1000
        myAcc.withdraw(2600f); // trying to withdraw 2600 (should fail min balance check)
        myAcc.withdraw(1000f); // withdrawing 1000 (should work)
        myAcc.calculateInterest(); // printing 5% interest on remaining balance
    }
}

/*
 * Summary: This file shows abstraction, inheritance, private data hiding and method overriding with a bank example.
 * BankAccount is an abstract class keeping balance private and giving deposit, withdraw and getBalance methods.
 * SavingsAccount and CurrentAccount extend it with their own withdraw rules and interest calculations.
 * In main, we create a SavingsAccount object and test deposit, failed/success withdraw and interest output.
 */