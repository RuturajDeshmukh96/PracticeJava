package CollectionFrameworks; // package declaration
import java.util.LinkedList; // importing LinkedList class
public class LinkedData { // class holding a name field
    String  name ; // varible to store name
    public LinkedData (String name){ // constructor to set name
    this.name = name ; // assigning passed name to object
    System.out.println("The Name is : " + name ); // printing name when objct is created
    }
}
class Link { // driver class with main method
    public static void main(String[] args ) { // main method entry point
        LinkedList<LinkedData> L = new LinkedList <>(); // creating LinkedList of LinkedData objects

        LinkedData d = new LinkedData("Rutu"); // creating object d
         LinkedData d1 = new LinkedData("Rutu1"); // creating object d1
         LinkedData d2= new LinkedData("Rutu2"); // creating object d2
         LinkedData d3 = new LinkedData("Rutu3"); // creating object d3
         LinkedData d4 = new LinkedData("Rutu4"); // creating object d4
        LinkedData  d10 = new LinkedData("Rutu10"); // creating object d10
        //L.add(3,d10);
        L.add(d); // adding d at end of list
         L.add(d1); // adding d1 at end
         L.add(d2); // adding d2 at end
         L.add(d3); // adding d3 at end
         L.add(d4); // adding d4 at end
        L.add(3,d10); // inserting d10 specifically at index 3

        L.removeLast(); // removing the last elemet from the LinkedList
        L.addFirst(new LinkedData  ("Ram")); // adding "Ram" at the very front of the list


        for (LinkedData l : L){ // looping through every item in LinkedList
            System.out.println(l.name); // printing name of each LinkedData object
        }
    }
}

/*
 * Main concept: LinkedList positional add, addFirst(), and removeLast().
 * This program creates LinkedData objects, adds them into a LinkedList,
 * inserts one at index 3, removes the last item, and inserts "Ram" at
 * the start before printing all names in the final list.
 */