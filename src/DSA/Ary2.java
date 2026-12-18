package DSA; // package name
import java.util.*; // importing HashMap and other util classes
// class representing a person with name and age
public class Ary2 {
    String name; // stores person name
    int age ; // stores person age
    // constructor to set name and age
    public Ary2 (String name , int age ){
        this.name = name ; // assigning name
        this.age = age ; // assigning age

    }
    // method to print age and name nicely
    public void show() {
        System.out.println(" | age :  " + age + " | name :  " +  name +"   |" );
    }
}
// second class with main method
class Art{
    // main method starts the program
    public static void main(String[] args) {
        // creating HashMap with Integer key and Ary2 object value
        HashMap<Integer,Ary2> Dove = new HashMap();
        // creating three Ary2 objects
        Ary2 a1 = new Ary2("Ruturaj",21);
        Ary2 a2 = new Ary2("Raj",23);
        Ary2 a3 = new Ary2("Gnya",34);

        // putting objects into HashMap with IDs as keys
        Dove.put(101,a1);
        Dove.put(102,a2);
        Dove.put(103,a3);


        // looping through all keys in HashMap
        for (Integer k : Dove.keySet()){
            System.out.println(k); // printing the key number
            Ary2 a = Dove.get(k); // getting Ary2 objct for key k
            a.show(); // calling show() to print person details
        }


    }
}

/*
 * This file shows how to store custom objects inside a HashMap.
 * Ary2 holds name and age with a show() methd to print them.
 * In Art.main we map integer keys (101, 102, 103) to Ary2 objects in Dove.
 * Then a for-each loop over keySet() gets each object and prints its info.
 */