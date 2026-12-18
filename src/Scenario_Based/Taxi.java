package Scenario_Based; // package name

public class Taxi { // parent class Taxi

    public void Oldtaxi () { // parent method for taxi fare

        System.out.println("The old taxi is pay based on meter reading "); // prints meter reading message

    }
}
class old extends Taxi { // child class old extending Taxi

    @Override // overrides Oldtaxi method from Taxi

    public void Oldtaxi() { // child version of Oldtaxi
        System.out.println("the uber taxi is pay based on the km "); // prints km based message

    }
}
class Ola { // main class Ola

    public static void main(String [] args ){ // main method starts here

        Taxi obj = new Taxi (); // making object of parent Taxi class
        obj.Oldtaxi(); // calls parent Oldtaxi methd
    }
}

/*
 * Summary: This program sets up inheritance and overriding with Taxi classes.
 * Child class old extends Taxi and overrides the Oldtaxi method.
 * Becuase main creates a Taxi object directly, calling Oldtaxi
 * runs the parent version and prints the meter reading line.
 */