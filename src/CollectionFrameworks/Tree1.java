package CollectionFrameworks; // package name

//import java.sql.SQLOutput;
import java.util.TreeSet; // importing TreeSet class

public class Tree1 { // class Tree1 holding an int value
int name ; // varible named name storing an integer
    public Tree1(int  name ){ // constructor to assign name
        this.name = name ; // setting instance varible
        System.out.println("This  is  the  end "); // printing message whenever object is created
    }
}
class Tree2 { // class with main method
    public static void main (String [] main ) { // main methd starts here

        TreeSet<Tree1> run = new TreeSet<>(); // creating TreeSet for Tree1 objects
        Tree1 t1 = new Tree1(90); // creating first Tree1 object with 90
        Tree1 t2 = new Tree1(11); // creating second Tree1 object with 11
        Tree1 t3 = new Tree1(33); // creating third Tree1 object with 33

        run.add(t1); // trying to add t1 into TreeSet
        run.add(t2); // adding t2 into TreeSet
        run.add(t3); // adding t3 into TreeSet
        //     run.add(t2);

            System.out.println(run); // printing TreeSet contents

// not working it need to comprable for running
    }
}

/*
 * Main consept: Understanding why TreeSet needs Comparable for custom objects.
 * This program creates three Tree1 objects and tries to put them in a TreeSet.
 * As noted in the student's own comment at the bottom, Tree1 must implement
 * Comparable so TreeSet knows how to compare and sort the objects.
 */