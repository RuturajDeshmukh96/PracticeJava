package CollectionFrameworks; // package declaration

import java.util.LinkedList; // importing LinkedList class

public class Data{ // class Data representing an entry with a name

    String name; // varible to store name

    public Data(String name ) { // constructor taking name
   this.name = name ; // assigning name to current object
   System.out.println("This is Printing the Name : " + name ); // printing name whenever object is made
    }
}
class Data1 { // class with main method to practice LinkedList
    public static void main(String [] args ){ // main methd
        LinkedList<Data> data = new LinkedList<>(); // creating LinkedList to hold Data objects
        Data d1 = new Data("Ruturaj"); // making first Data object
        Data d2 = new Data("Rahul"); // making second Data object
        Data d3 = new Data("Rohit"); // making third Data object
        Data d4 = new Data("Ronaldo"); // making fourth Data object
        Data d5 = new Data("Messi"); // making fifth Data object

        System.out.println("This is listing the List now :- Data\n" ); // printing message before list operations

        data.add(d1); // adding d1 to LinkedList
        data.add(d2); // adding d2 to LinkedList
        data.add(d3); // adding d3 to LinkedList
        data.add(d4); // adding d4 to LinkedList
        data.add(d5); // adding d5 to LinkedList





        data.addFirst(new Data("dj\n")); // inserting new Data object at the very start of LinkedList
        data.remove(d5); // removing d5 ("Messi") from the list
      //  Data.removeLast();
        for (Data d : data){ // for-each loop through remaining elements
        System.out.println(d.name); // printing name of each Data objct
    }}
}

/*
 * Main concept: Working with LinkedList and custom objects.
 * This program creates several Data objects, adds them to a LinkedList,
 * inserts a new element at the front with addFirst(), and removes one
 * element before looping through to print all remaining names.
 */