package Scenario_Based; // package declaration

class OverRidding { // parent class OverRidding

    public void drive() { // parent drive method
        System.out.println("old car running with 50kmh speed"); // prints old car speed
    }
}
    class Son extends OverRidding { // child class Son extends parent class

        @Override // marks that drive method is overridden here

        public void drive() { // new drive method in child class
            System.out.println("the new car is running  with 300 kmh speed"); // prints new car speed
        }
    }
class Ridding { // main class Ridding

    public static void main (String [] raj){ // main method to test overriding

        Son obj = new Son(); // creating object of Son class

        obj.drive(); // calling drive method of Son class
    }
}

/*
 * Summary: This programe explains method overriding using a car example.
 * Child class Son inherits OverRidding and writes its own drive method.
 * When Son object calls drive(), the child statment runs instead of parent,
 * printing the 300 kmh speed message.
 */
