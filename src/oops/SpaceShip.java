package oops; // package declaration

public class SpaceShip { // parent class for spaceships
    String shipName; // ship name varible
    int energy = 100; // default energy value
    public SpaceShip(String shipName ,int energy ){ // parent constructor
       this.shipName = shipName  ; // saving shipName
       this.energy=energy; // saving starting energy
       System.out.println("System Online: " + shipName); // prints online message

    }
    public void hyperDrive(){ // parent method that uses 10 energy
        energy = energy - 10; // subtracting 10 energy
    }
    public static void main(String [] args ){ // main method starts execution
        Fightership Xwing = new Fightership("X-Wing",500,25); // creating Fightership object
        Xwing.hyperDrive(); // calls overridden hyperDrive() (uses 20 energy)
        Xwing.attack(4); // firing 4 missiles (25 -> 21)
        Xwing.attack(20); // firing 20 missiles (21 -> 1)

        cargoship go = new cargoship(100,"X-king"); // creating cargoship object
        go.hyperDrive(); // calls overridden hyperDrive() (uses 5 energy)

        System.out.println("Final Stats -> Fighter Energy: " + Xwing.energy + " | Cargo Energy: " + go.energy); // printing final energies

    }
}
class Fightership extends SpaceShip { // first child class inheriting SpaceShip
    int missiles; // extra variable for missiles

    public Fightership(String shipName, int energy, int missiles) { // Fightership constructor
        super(shipName, energy); // calling parent SpaceShip constructor
        this.missiles = missiles; // storing missiles
    }

    @Override // overriding hyperDrive for fighter ship
    public void hyperDrive() {
        energy = energy - 20; // fighter uses 20 energy
        System.out.println("Fighter Jet Light-Speed Jump! ⚡ Energy left: " + energy); // prints energy left
    }

    public void attack(int count) { // method to fire missiles
        if (missiles >= count) { // checking if enough missiles are available
            missiles = missiles - count; // reducing missiles count
            System.out.println("Target locked! Fired " + count + " missiles! Remaining: " + missiles); // prints fired count
        }else { // if not enough missiles
            System.out.println("Warning: Not enough missiles! "); // warning statment
        }
    }
}
class cargoship extends SpaceShip { // second child class inheriting SpaceShip
    int shieldHealth; // shield health variable
    public cargoship( int  energy  , String shipName ){ // cargoship constructor (note parameter order)
        super(shipName,energy); // passing shipName and energy to parent
        this.shieldHealth= shieldHealth; // assigns field to itself (default 0)
    }
    @Override // overriding hyperDrive for cargo ship
    public void hyperDrive() {
        energy = energy - 5; // cargo ship uses only 5 energy
        System.out.println("Heavy Cargo jumping slowly...  Energy left: " + energy ); // prints energy left
    }

}

/*
 * Summary: This file shows hierarchical inheritance and method overriding with spaceships.
 * SpaceShip is the parent class, while both Fightership and cargoship extend it.
 * Each child class overrides hyperDrive() to subtract a different amount of energy.
 * In main, we create one Fightership and one cargoship, run their methods, and print final stats.
 */