package CollectionFrameworks; // package declaration
import java.util.HashMap; // importing HashMap class
public class Hash3 { // class storing protected student fields
    protected  String name ; // protected varible for student name
     protected  int age ; // protected varible for student age
    public Hash3 (String  name , int age) { // constructor to set name and age
        this.name = name ; // setting name
        this.age = age ; // setting age
        System.out.println("The Name of Stud is : "+ name +"\n"+ "The age of stud is : "+ age ); // printing student info

    }
}
class Hush { // class with main method
    public static void main(String [] args ){ // main methd starts here
        HashMap<Integer ,Hash3> info = new HashMap<> (); // creating HashMap with Integer keys and Hash3 values
        Hash3 h1 = new Hash3("Ruturaj",23); // making first student object
        Hash3 h2 = new Hash3 ("Vijay",22); // making second student object
        Hash3 h3 = new Hash3("Ganesh",22); // making third student object

        info.put(101,h1); // adding key 101 with h1
        info.put(102,h2); // adding key 102 with h2
        info.put(103,h3); // adding key 103 with h3
        info.put(104,new Hash3("Digvijay",23)); // adding key 104 with new Hash3 object directly

        for (int data : info.keySet()){ // loopng over all keys in info HashMap
            System.out.println(data); // printing each key
        }


    }

}

/*
 * Main concept: HashMap with Integer keys and custom object values.
 * This program creates Hash3 student objects (which print their details
 * inside the constructor), puts them into a HashMap under keys 101-104,
 * and loops through keySet() to print all keys.
 */