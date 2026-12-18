package oops; // package declaration

public class Vehicle { // parent class Vehicle
    int speed; // car speed variable
    String name ; // car name variable
    public Vehicle(String name , int speed ){ // parent constructor
        this.speed=speed; // setting speed
        this.name = name ; // setting name
        System.out.println("The  car name  is " + name + "  " + " current speed is " + speed); // printing vehicle info

    }
    public void Run (){ // parent Run method
        System.out.println(" lets drive "); // drive message
    }
    public void startengine(){ // parent startengine method
        System.out.println("Engine is started ....!!! vroom...vroom "); // engine sound message
    }
}
interface op{ // interface with fly and default nitro method
    void fly (); // abstract fly method
    default void nitro(){ // defult nitro method inside interface
        System.out.println(" The car is running now on the nitrooooooo......."); // nitro message
    }
}
class Monstercar  extends Vehicle implements  op { // child class extending Vehicle and implementing op

    int laps; // varible for laps
    int accidents; // variable for accidents

    public Monstercar(int speed, String name) { // child constructor
        super(name, speed); // calling parent Vehicle constructor
    }

    public static void main(String[] args) { // main method starts program
        Monstercar obj = new Monstercar(301, "TOYOTA SUPRAAA"); // creating Monstercar object
        obj.Run(); // calling overridden Run()

        obj.startengine(); // calling overridden startengine()
        obj.nitro(); // calling interface default nitro()
        obj.fly(); // calling overridden fly()
        main(111, 12); // calling overloaded main method with two ints


    }

    @Override // implementing abstract fly method from op interface
    public void fly() {
        System.out.println(" The car is flying now using the nitrooo"); // flying message
    }

    @Override // overriding Run from Vehicle
    public void Run() {
        // super.Run();
        System.out.println("the car is start and running like a  rocket"); // child Run message
    }

    @Override // overriding startengine from Vehicle
    public void startengine() {
        System.out.println("engine is started "); // child startengine message
        // super.startengine();
    }


    public static void main(int laps, int accidents) { // overloaded main method (Java allows overloading main)
        System.out.println(" this is from  overloading "); // prints overloading message

    }
}

/*
 * Summary: This file practices inheritance, interface, overriding and overloading the main method.
 * Vehicle is the parent class and op is an interface with abstract fly() and default nitro().
 * Monstercar extends Vehicle, implements op, overrides parent/interface methods, and overloads main().
 * Inside standard main, we create obj, call all its methods, and also call main(111, 12).
 */