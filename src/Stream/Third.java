package Stream; // package name
import java.util.stream.Stream; // importing Stream
import java.util.List; // importing List
import java.util.Arrays; // importing Arrays
public class Third { // class practicing stream operations
    public static void main(String[] args){ // main methd starts here

        List<Integer> list = Arrays.asList(1,2,3,44,55,220,55,88,2,99,400,2,333,111); // creating list of integers

        List<Integer> mystream = list.stream(). // turning list into stream
                filter(x -> x % 2 == 0). // keeping even numbers only
                map(x -> x *2). // multiplying each kept number by 2
                sorted().distinct(). // sorting ascending and removing duplicates
                toList(); // collecting final values into mystream list
        System.out.println(mystream); // printng final list

    }
}

/*
This programe is another practice example of using Java Streams on a List of integers.
It filters for even numbers, doubles each of them with map, sorts them, and drops duplicates.
The final values are stored in a new List using toList() and printed out.
Helps reinforce the order of stream steps and lambda syntax.
*/
