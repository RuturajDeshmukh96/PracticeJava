package CollectionFrameworks; // package name
import java.util.HashMap; // importing HashMap class
public class HashM { // class to practice HashMap with String keys and Integer values
    public static void main (String[] args){ // main method starts here
        HashMap<String,Integer > done =  new HashMap<>(); // creating HashMap mapping String to Integer

        done.put("Rutu :-",1); // adding key "Rutu :-" with value 1
        done.put("RD :-",4); // adding key "RD :-" with value 4
        done.put("aj :-",2); // adding key "aj :-" with value 2
        done.put("dj :-",3); // adding key "dj :-" with value 3
        done.put("rj : ",3); // adding key "rj : " with value 3
        done.remove("aj : ",2); // trying to remove entry matching key "aj : " and value 2


        for (String d : done.keySet()){ // looping through every String key in done
            System.out.println(d); // printing each key name
        }


    }
}

/*
 * Main concept: HashMap put(), remove(), and keySet() iteration.
 * This program creates a HashMap of String keys and Integer values,
 * inserts five entries, calls remove(key, value) on one entry,
 * and then prints out all keys currently in the map.
 */
