package Stream; // package name for stream practice
import NEXT_CHAPTER.Array; // unused import from earlier

import java.util.List; // importing List interface
import java.util.Arrays; // importing Arrays helper to make lists quickly
import java.util.stream.Stream; // importing Stream class
//import java.util.Array;
public class First { // class to practice Java streams

public static void main(String [ ] arg ) { // main method starts here

    List <Integer> one = Arrays.asList(1,22,3,44,55,22,11,33,11,88,33,90,90); // making a fixed list with duplicate numbers
    List  <Integer> mystream = one.stream(). // turning list into a stream
            filter(x-> x % 2 == 0). // keeping only even numbers
            distinct(). // removing duplicate values
            sorted().toList(); // sorting small to big and collecting back into a List
    System.out.println(mystream); // printng the final filtered list
}
}
// what i learn ?
// to list  is used to collect the final  processed data into a new List.
// the distinct () function is used to the remove duplu from the list
// the sorted () is used to the sortt the list
// in the filter we prform opration using the lambda

/*
This programe practices chaining Java Stream operations on a list of integers.
It filters out odd numbers so only even ones stay, removes duplicates with distinct(),
and sorts the remaining values in ascending order before saving to a new list.
Great intro to lambda expressions and stream pipelines.
*/