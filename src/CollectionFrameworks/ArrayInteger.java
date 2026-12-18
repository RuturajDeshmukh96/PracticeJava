package CollectionFrameworks; // package name
import java.util.ArrayList ; // importing ArrayList class
public class ArrayInteger { // class to practice ArrayList with Integer wrapper type
    public static void main (String [] arg ){ // main method

        ArrayList<Integer> Score = new ArrayList <>(); // creating ArrayList that stores Integer values

     Score.add(12); // adding 12 to Score list
        Score.add(13); // adding 13 to Score list
        Score.add(15); // adding 15 to Score list
        Score.add(0); // adding 0 to Score list
        Score.remove(Integer.valueOf(0)); // removing value 0 (using Integer.valueOf so it removes value not index)
        System.out.println( "The size of Array is :- \n " + Score.size()); // printing total elements left in list
  System.out.println("The score are :- "); // printing heading before scores
  for (Integer s :Score ){ // for-each loop through every Integer in Score
      System.out.println(s); // printng each score value
  }

    }
}

/*
 * Main concept: ArrayList of Integer objects and removing by value.
 * This program adds four numbers into an Integer ArrayList and removes
 * the number 0 specifically using Integer.valueOf(0) instead of index 0.
 * Finally it prints the list size and all remaining scores.
 */
