package oops; // package oops

public class Gun { // class representing a gun with ammo tracking
    private String gunName; // private name of the gun

    private int ammo; // private ammo count

    public Gun (String gunName){ // constructor to set gun name and start with 30 bullets
        this. gunName=gunName; // storing gunName
        this. ammo = 30  ; // starting ammo set to 30
        System.out.println("Gun Equipped : " + gunName); // printing equipped gun message
    }
    public String getGunName() { // getter for gunName
        return getGunName(); // calls itself here instead of returning gunName field
    }
    public int getAmmo(){ // getter for ammo
        return getAmmo(); // calls itself here instead of returning ammo field
    }
    public  void shoot (int bulletfired ){ // method to fire bullets
        ammo = ammo - bulletfired; // subtracting fired bullets from ammo
        if (ammo <= 0 ){ // checking if ammo ran out
            System.out.println(" Out of Ammo! Reload needed! "); // empty magazine warning
        }else { // if bullets are still left
            System.out.println("Bullets left: " + ammo); // printng remaining ammo
        }
    }
    public int reload (int extrabullets ) { // method to add bullets back into magazine
        ammo = ammo + extrabullets; // adding extra bullets to current ammo
        if (ammo > 30) { // checking if ammo crossed max limit of 30
            ammo = 30; // capping ammo at 30
            System.out.println("Magazine is FULL! (30/30)..!"); // full magazine message
        } else { // when ammo is 30 or less
            System.out.println("magazine is full " + ammo); // printing current ammo

        }
        return extrabullets; // retun extrabullets count
    }
    public static void main (String [] args  ){ // main method where program begins
        Gun ak = new Gun ("Ak-47" ) ; // creating Gun object named ak
        ak.shoot(10); // firing 10 bullets
        ak.shoot(10); // firing 10 more bullets
        ak.reload(230); // reloading with 230 bullets (gets capped at 30)
    }
}

/*
 * Summary: This file creates a Gun class to practice constructors, private fields and methods.
 * When a Gun object is made, it gets a name and starts with 30 bullets in ammo.
 * shoot() decreases ammo and checks if empty, while reload() adds bullets up to a max of 30.
 * In main, we equip an Ak-47, shoot twice and then reload the gun.
 */