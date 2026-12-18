package oops; // package oops

import javax.swing.*; // unused swing import

public class Survivor { // parent class for survival game player
    String playerName ; // player name variable
     int health ; // player health variable
    public Survivor (String playerName,int health) { // parent constructor
        this.playerName = playerName; // storing playerName
        this.health = health; // storing health
    }
        public void heal () { // parent heal method
             System.out.println("player is using bandage and healing  "); // bandage message

        }
    }
interface CombatAction{ // interface for combat moves
    void meleeattack(); // abstract melee attack method
    default void throwbomb (){ // default method with body inside interface
        System.out.println("Grenade thrown! BOOM! 💣"); // grenade message
    }
}
class zombie extends Survivor implements CombatAction { // child class extending Survivor and implementing CombatAction
    int ammo; // ammo count variable

    public zombie(String playername, int health, int ammo) { // constructor for zombie class
        super(playername, health); // passing name and health to Survivor constructor
        this.ammo = ammo; // storing ammo
    }

    @Override // overriding heal method from Survivor

    public void heal() {
        System.out.println("plyer is using the medikit for health boost..! "); // medikit message

    }

    @Override // implementing abstract meleeattack from CombatAction
    public void meleeattack() {
        System.out.println("Swinging the Katana sword! Slash! ⚔️"); // katana message
    }

    public void shoot() { // shoot method with no parameters
        if (health >= 20) { // checking if player has enough health
            System.out.println("Attack fire on enemy"); // fires at enemy
        } else { // if health is below 20
            System.out.println("use medikit need to cover.."); // low health message
        }
    }

    public void shoot(int bulletsToFire) { // overloaded shoot methd taking bullet count
        if (bulletsToFire <= ammo) { // checking if we have enough bullets
            this.ammo = this.ammo - bulletsToFire; // subtracting fired bullets
            System.out.println("Fired " + bulletsToFire + " bullets! Remaining Ammo: " + this.ammo); // prints remaining ammo
        } else { // when bulletsToFire is more than ammo

            System.out.println("Click click! Out of ammo! Reload! 🔄"); // out of ammo message

        }

    }

    public static void main(String[] args) { // main method starts program

        zombie war = new zombie("Ruturaj ", 100, 500); // creating zombie object war
        war.heal(); // calling overridden heal()
        war.meleeattack(); // calling overridden meleeattack()
        war.throwbomb(); // calling interface default throwbomb()
        war.shoot(); // calling shoot() without parameters
        war.shoot(115); // calling overloaded shoot(115)
        // war.headshot();


    Sniper gun = new Sniper("ruturaj ", 100, 200); // creating Sniper objct gun
    gun.headshot(); // calling headshot() on Sniper object
}
    }

class Sniper extends Survivor{ // another child class extending Survivor

    int sniperAmmo; // sniper bullets count

    public Sniper(String playername, int health , int sniperAmmo){ // Sniper constructor
        super("Ruturaj ", 100); // calling Survivor constructor with fixed name and health
        this.sniperAmmo=sniperAmmo; // storing sniperAmmo
    }
    public void headshot (){ // method to fire one sniper shot
        if (sniperAmmo > 0 ){ // checking if sniper ammo is left
            this.sniperAmmo= sniperAmmo -1 ; // decreasing ammo by 1
            System.out.println("BOOM! 🎯 Perfect Headshot!"); // headshot message
        }else { // if sniperAmmo is 0
            System.out.println("Out of sniper ammo!"); // empty ammo message
        }
    }

}

/*
 * Summary: This file uses inheritance, an interface, overriding and overloading in a game scenario.
 * Survivor is the parent class, CombatAction is an interface, and zombie and Sniper extend Survivor.
 * Class zombie overrides heal() and meleeattack() and overloads shoot() for different shooting styles.
 * In main, we create both a zombie object and a Sniper object and run their combat actions.
 */

