package CollectionFrameworks; // package name
import java.util.HashMap ; // importing HashMap for key-value storage
public class Hash1 { // class Hash1 storing name and roll number

    String name ; // varible for student name
    int roll ; // varible for roll number
    public  Hash1 (String name , int roll ) { // constructor to set name and roll
        this.name = name ; // assigning name
        this.roll = roll ; // assigning roll
        System.out.println("The Name is : " + name + "The Age is : " + roll ); // printing details on creation
    }
}
class Hash2 { // driver class with main method
    public static void main(String [] args ) { // main method entry point
        HashMap<Integer , Hash1> info = new HashMap<>(); // creating HashMap with Integer key and Hash1 value
        Hash1 h0 = new Hash1("Ruturaj", 1); // creating first Hash1 object
        Hash1 h1 = new Hash1("Rutu", 2); // creating second Hash1 object
        Hash1 h2 = new Hash1("Rajesh", 3); // creating third Hash1 object
        Hash1 h3 = new Hash1("Raju", 4); // creating fourth Hash1 object

        info.put(101, h0); // putting key 101 mapped to h0
        info.put(102, h1); // putting key 102 mapped to h1
        info.put(103, h2); // putting key 103 mapped to h2
        info.put(104, h3); // putting key 104 mapped to h3
        info.put(105,new Hash1 ("Ram ,",33)); // putting key 105 with a new Hash1 objct inline

        for (int  data : info.keySet()){ // looping through all keys using keySet()

            System.out.println(data); // printing each integer key stored in the HashMap

        }

    }

}

/*
 * Main consept: Storing custom objects as values inside a HashMap.
 * This program maps Integer keys (101 to 105) to Hash1 objects
 * using the put() method. It then iterates over info.keySet()
 * to print all the keys present in the map.
 */