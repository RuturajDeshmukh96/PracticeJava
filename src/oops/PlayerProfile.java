    package oops; // package declaration
    public class PlayerProfile { // class for tracking player username and health
        private String username; // private username varible
        private int health1; // private health variable
        public PlayerProfile(String username, int  health) { // constructor for new player
            this.username = username ; // storing username
            this.health1 = 100 ; // setting starting health to 100
            System.out.println("New player name is " + username); // prints welcome message
        }
        public String getusername (){ // getter for username
            return username; // retun username
        }
        public int  gethealth1 () { // getter for health1
         return health1; // returns current health
        }
        public void takeDamage(int damage){ // method to reduce health when hit
            health1 = health1 - damage ; // subtracting damage from health1
            if (health1 < 10 ){ // checking if health dropped below 10
                System.out.println("Plyaerr is dead..!"); // game over message
            }else  { // if health is 10 or above
                System.out.println(" player is still surviving "); // surviving message
            }
        }
        public void heal(int potion){ // method to add health using a potion
            health1 = health1 + potion ; // adding potion value to health1
            if ( health1 > 100 ){ // checking if health went over max 100
                health1 = 100 ; // capping health at 100
                System.out.println(" The Playeer health is full..1"); // full health message
            }else { // if health is still 100 or less
                System.out.println(" Medicine Nedded "); // message saying still needs healing
            }
        }
        public static void main (String [] args ){ // main method starts program
            PlayerProfile Gamer = new PlayerProfile("Ruturaj...",100); // creating Gamer object
           System.out.println("Starting health " + Gamer.gethealth1()); // printing starting health
            Gamer.takeDamage(0); // taking 0 damage
            Gamer.heal(200); // healing by 200 (capped to 100)
            System.out.println("Final Health: " + Gamer.gethealth1()); // printng final health
        }
    }

/*
 * Summary: This file models a game player's profile with private username and health fields.
 * The constructor sets the username and starts health1 at 100, with getters to read them.
 * takeDamage() lowers health and checks if under 10, while heal() raises it up to a 100 limit.
 * In main, we create a PlayerProfile objct, test damage and healing, and print the final health.
 */