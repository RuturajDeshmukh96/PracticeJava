package oops; // package oops

public class Robot { // parent class Robot
    String modelname; // varible for robot model name
    int batterylevel; // variable for battery percentage
    public Robot(String modelname , int  batterylevel) { // constructor for Robot
        this.modelname=modelname; // storing modelname
        this.batterylevel=batterylevel; // storing batterylevel
        System.out.println("Robot " + modelname + " Booted up! Battery is : " + batterylevel); // prints boot message
    }

    public  boolean checkbattry() { // method returning true if battery is over 20
        if (batterylevel > 20) { // checking battery level
            return true; // enough battery
        } else { // if battery is 20 or lower
            return false; // low battery

        }
    }
}
interface CombactAI { // interface for combat features
    String enemyname = "Aliens "; // constant variable inside interface (public static final by default)
    void lockTarget(String enemyname ); // abstract method to lock onto target
   default void selfheal(){ // default method inside interface
       System.out.println("System healing... Battery restored! 🔋"); // prints healing message
   }
    }
    class Terminator extends Robot implements CombactAI { // child class extending Robot and using CombactAI
        int missiles; // number of missiles

        public Terminator(String modelname, int batterylevel, int missiles) { // child constructor
            super(modelname, batterylevel); // calling Robot parent constructor
            this.missiles = missiles; // setting missiles count
        }

        public static void main(String[] args) { // main method starts program

            Terminator robo = new Terminator("Jarvis ", 15, 50); // creating Terminator object with 15 battery
            robo.checkbattry(); // checking battery (returns false since 15 <= 20)
            robo.selfheal(); // calling interface default method
            robo.lockTarget(enemyname); // calling overridden lockTarget using interface constant
            robo.attack(); // calling attack with no arguments (checks battery)
            robo.attack(3); // calling overloaded attack to fire 3 missiles
            robo.attack(4); // firing 4 more missiles
        }

@Override // implementing abstract lockTarget from CombactAI

        public  void lockTarget(String enemyname){
    System.out.println("Target LOCKED on: " + enemyname  ); // prints locked target
            }

            public void attack(){ // attack method without parameters
                if (checkbattry()) { // calls checkbattry() to see if battery > 20
                    System.out.println("Laser Attack Fired! "); // fires laser if true
                } else { // runs when battery is low
                    System.out.println("Warning: Low Battery! Cannot attack! ⚠️"); // warning message
                }
            }
        public void attack(int count) { // overloaded attack method firing missiles
            if (this.missiles >= count) { // checking if missiles are enough
                this.missiles = this.missiles - count; // reducing missiles left
                System.out.println("Fired " + count + " missiles!  Remaining: " + this.missiles); // prints fired and left
            } else { // if not enough missiles
                System.out.println("Error: Not enough missiles! (You only have " + this.missiles + ")"); // error message
            }
        }
            }

/*
 * Summary: This programe combines inheritance, interface constants/methods, and method overloading.
 * Robot tracks modelname and batterylevel with checkbattry(), while CombactAI gives lockTarget and selfheal.
 * Terminator extends Robot and implements CombactAI, adding two overloaded attack() methods.
 * In main, robo starts with 15 battery so laser attack warns low battery, while missile attacks succeed.
 */






