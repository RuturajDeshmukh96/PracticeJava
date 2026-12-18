package Stream; // package name
import java.util.*; // importing java.util helpers
import java .util.stream.Stream; // importing Stream
public class Test { // class for one-line stream pipeline practice
    static void main() { // compact main method (Java 21+ unnamed/instance main style)


        List<Integer> done = Arrays.asList(11, 22, 11, 121, 1, 22, 55, 84, 5, 5, 516, 156, 456, 4866, 55, 15, 511, 11, 54); // list with lots of numbers
        List<Integer> my = done.stream().filter(x -> x % 2 == 0).map(x -> x + 2).distinct().sorted().toList(); // keeps evens, adds 2, removes dupes, sorts, saves to list

        System.out.println(my); // printng the processed list
    }

}

/*
This quick test file runs a whole Stream chain in a single readable line.
From the list done, it keeps even numbers, adds 2 to each via map(), removes duplicates,
and sorts them before collecting into a new list called my.
Finally it prints out the resulting list to check the output.
*/