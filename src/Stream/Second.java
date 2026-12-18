package Stream; // package name
import java.util.*; // importing collections like List and Arrays
import java.util.stream.Stream; // importing Stream
public class Second { // class to practice filter and map with streams
public static void main (String [] args ){ // main methd starts execution


    List<Integer> line = Arrays.asList(22,11,33,44,66,77,884,33,44,5522,1111,1,11); // creating list of numbers
    System.out.println("Original List " + line); // printing original list before stream changes

    List<Integer> mystrem = line.stream(). // starting stream from the list

            filter(x -> x % 2 ==0 ). // keeping only even numbers

            map(x -> x*2).sorted(). // doubling each remaining number then sorting them

            distinct(). // removing any duplicate values

            toList(); // converting stream back to a List

  System.out.println("Streamed List " + mystrem); // printing the final list
}



}
// what i learn
// filter - It is used to filter elements based on a given condition
// map - It works on the elements and applies a given operation or calculation to transform them.
// to list - It collects the final processed data and stores it into a new

/*
This file builds on basic streams by adding map() alongside filter(), sorted(), and distinct().
It takes an original integer list, keeps even numbers, multiplies each by 2,
sorts them, removes duplicates, and saves the result in a new list.
Helpful for seeing how stream steps run one after another in a pipeline.
*/