package CollectionFrameworks; // package name
import java.util.*; // importing java.util classes like HashMap


public class Hats { // class storing student name, age, and marks
    String name ; // varible for name
    int age ; // varible for age
    float marks ; // variable for marks

    public Hats (String name , int age , float marks) { // constructor to set all fields
        this.name = name ; // assigning name
        this.age = age ; // assigning age
        this.marks = marks ; // assigning marks
    }
    public void show () { // method to print student details in one line
        System.out.println(" | The Name Is :- " + name + " | The Age Is :- " + age + " | The Marks are :- " + marks); // printing formatted details
    }
}
class Dec { // class containing main method
    public static void main(String[] a) { // main method starts here
        HashMap<Integer, Hats> Stud = new HashMap(); // creating HashMap with Integer key and Hats value
        Hats h = new Hats("Ruturaj", 21, 89.0f); // creating first Hats object
        Hats h1 = new Hats("avinash", 21, 90.0f); // creating second Hats object
        Hats h3 = new Hats("Ganesh", 22, 91.9f); // creating third Hats object

        Stud.put(101, h); // putting key 101 with h
        Stud.put(102, h1); // putting key 102 with h1
        Stud.put(103, h3); // putting key 103 with h3
       //  Stud.remove()


        Stud.putIfAbsent(104 , new Hats("Parade", 44,96f)); // adds key 104 only if key 104 is not already present
        Stud.replace(102,new Hats("Avinash",12,90.0f)); // replaces value at existing key 102





        for (Integer i : Stud.keySet()) { // loopng over all keys in Stud map
            System.out.println(i); // printing key number

            Hats info = Stud.get(i); // getting Hats objct for key i
            info.show(); // calling show() to display the object's fields
        }
    }
}

/*
 * Main consept: Using putIfAbsent() and replace() on a HashMap.
 * This program maps Integer IDs to Hats objects, adds a new entry safely
 * using putIfAbsent(), updates key 102 using replace(), and then
 * loops through all keys to print every entry's ID and details.
 */