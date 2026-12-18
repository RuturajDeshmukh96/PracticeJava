package Poly; // this file is in the Poly package

// १. मॉन्स्टर क्लास (स्वतंत्र)
class Monster { // parent class for game enemies
    String name; // varible to store monster name
    int health; // stores monster health points

    public Monster(String name, int health) { // constructor to set values when monster is created
        this.name = name; // assigning name to current objct
        this.health = health; // setting health value
        System.out.println("Spawned a monster: " + this.name); // prints spawned monster message
    }
}

// २. ड्रॅगन क्लास (हा सुद्धा स्वतंत्र, जो मॉन्स्टरकडून गुण घेतो)
class Dragon extends Monster { // Dragon inherits properties from Monster
    int firePower; // extra field only for dragons

    public Dragon(String name, int health, int firePower) { // constructor for dragon
        super(name, health); // calling parent Monster constructor using super
        this.firePower = firePower; // setting fire power value
        System.out.println("Wait... " + this.name + " is a Boss! It has " + this.firePower + " fire power!"); // prints boss info
    }
}

// ३. आपला मुख्य गेम क्लास (ज्याच्यात main method आहे)
public class Game { // main public class matching file name
    public static void main(String[] args) { // main method where execution starts
        System.out.println("--- LEVEL 1 START ---"); // prints game start line

        Monster normalEnemy = new Monster("Swamp Goblin", 50); // creating a normal Monster object
        Game myGame = new Game(); // creating Game object to call its methods
        myGame.level(normalEnemy, 1); // calling level method for normal enemy

        Dragon boss = new Dragon("Eden Dragon", 10000, 500); // creating Dragon boss object
        myGame.lev(boss, 100); // calling lev method for boss
    }

    public void level(Monster m, int level) { // method taking Monster object and level
        System.out.println("its an " + level + " level Enemy"); // prints enemy level
    }

    public void lev(Dragon d, int level) { // method taking Dragon object and level
        System.out.println("its an " + level + " level Enemy"); // prints boss level
    }
}

/*
 * Summary: This programe covers inheritance, constructors, and passing objects to methods.
 * Dragon extends Monster and uses super() to pass name and health to the parent constructor.
 * Inside main, we make a normal Monster and a Dragon boss, then call Game methods on them.
 * Overall it shows how child classes reuse parent fields while adding their own features.
 */