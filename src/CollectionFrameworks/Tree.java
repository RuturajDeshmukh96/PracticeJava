package CollectionFrameworks; // package declaration
import java.util.TreeSet; // importing TreeSet (sorted set collection)
public class Tree { // class Tree holding an int score
    int score  ; // varible to store score
    public Tree (int score ){ // constructor taking score paramter
        this.score = score ; // setting score field
    }
}
class No1 { // driver class with main method
    public static void main (String [] arg ){ // main method starts here
        TreeSet<Tree> data = new TreeSet<>(); // creating TreeSet for Tree objects (needs Comparable to sort)
        Tree t0 = new Tree(65); // creating Tree object with score 65
        Tree t1= new Tree(25); // creating Tree object with score 25
        Tree t2 = new Tree(42); // creating Tree object with score 42
        Tree t3 = new Tree(99); // creating Tree object with score 99
        Tree t4 = new Tree(19); // creating Tree object with score 19

        data.add(t0); // trying to add t0 into TreeSet (throws ClassCastException without Comparable)
        data.add(t1); // adding t1 into TreeSet
        data.add(t2); // adding t2 into TreeSet
        data.add(t3); // adding t3 into TreeSet
        data.add(t4); // adding t4 into TreeSet
       // data.add(t0);


      for ( Tree s : data) { // looping over TreeSet elements
      System.out.println(s.score); // printing score of each Tree objct
      }
    }
}

/*
 * Main concept: Trying to store custom objects inside a TreeSet.
 * TreeSet automatically keeps items sorted, so custom classes like Tree
 * must implement Comparable (otherwise adding throws ClassCastException).
 * This practice file sets up five Tree objects and tries adding them to TreeSet.
 */