package oops; // keeping this class in oops package
public class Armor { // parent class for armor suit
    String suitename ; // varible to store name of suit
    int powerlevel; // variable to store power level number

    public Armor (String suitename , int powerlevel){ // constructor to set values when object is made
        this.suitename=suitename; // setting current object's suitename
        this.powerlevel=powerlevel; // setting current object's powerlevel
        System.out.println("The constructor is created here..! "); // prints message when constructor runs
    }
public void fly(){ // normal method in parent class
        System.out.println("Normal thrusters ON! Taking off..."); // printing takeoff message

}
}
interface WeaponSystem { // interface with weapon rules
    void fire(); // abstract method by default in interface
    default void scantarget (){ // default methd with body inside interface
        System.out.println("scanning area... enemy detected"); // prints scan output
    }
}
class Hulkbuster  extends Armor implements WeaponSystem { // child class extending Armor and using WeaponSystem interface
    int rockets; // extra variable for rocket count
    public Hulkbuster(String suitename , int powerlevel, int rockets) { // child constructor
        super(suitename, powerlevel); // calling parent Armor constructor
        this.rockets=rockets; // saving rockets count in this object
    }
        public static void main(String [] args ){ // main method, program starts here

        Hulkbuster Avenger = new Hulkbuster("IronSuite",100,100); // making Hulkbuster object with values

        Avenger.fly(); // calling overridden fly method
        Avenger.fire(); // calling fire method from interface
        Avenger.scantarget(); // calling default interface method
        Avenger.attack(); // calling attack without parameters
        Avenger.attack(25); // calling overloaded attack with int parameter
        }
        @Override // overriding fly method from Armor
       public void fly(){
        System.out.println("Heavy Thrusters Activated! Flying like a beast!!!"); // new fly message
        }
        @Override // giving body to fire method from WeaponSystem
        public void fire (){
        System.out.println("This is abstract method "); // prints fire message

        }

        public void attack (){ // attack method with no input
        if (powerlevel>20){ // checking if power is more than 20
            System.out.println("Laser attack successful!"); // runs when power is enough
        }else{ // runs if power is 20 or less
            System.out.println("System Error: Power too low for lasers! "); // low power message
        }
        }
        int count = 15 ; // instance variable for default count
        public void attack (int count){ // overloaded attack method taking rocket count
        if (rockets >= count){ // checking if we have enough rockets
            System.out.println("The remaining rockets are : " + (count - rockets)); // printing difference
            return; // exits the method early


        }
        }

    }

/*
 * Summary: This file mixes inheritance, interface, method overriding and overloading in one programe.
 * Armor is the parent class and WeaponSystem is an interface with a default method.
 * Hulkbuster inherits from Armor, implements WeaponSystem, and adds its own attack methods.
 * In main, we create an Avenger object and call all the inherited, overridden and overloaded methods.
 */
