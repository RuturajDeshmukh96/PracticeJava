package Stream; // package name
import NEXT_CHAPTER.Array; // unused import

import java.util.Arrays; // importing Arrays helper
import java.util.List; // importing List
import java.util.ArrayList; // importing ArrayList
import java.util.stream.Stream; // importing Stream class


public class Start { // class showing how to create streams from list and array

    public static void main(String[] args) { // main method starts here

        List<String> list = Arrays.asList("Apple ", "banana", "Mango"); // making a String list
        Stream<String> mystream = list.stream(); // creating a stream from the list

        String[] array = {"Apple ", "banana", "Mango"}; // making a String arrey

        Stream<String> myar = Arrays.stream(array); // creating a stream from the array using Arrays.stream
    }
}
//    List<String> lst = Arrays.asList("dfg", "lkd", "lskds");
//
//    Stream<String> myStream = lst.stream();
//
//
//    String[] array = {"ksjs", ";slk", "ldks"};
//
//
//    Stream<String> mystr = Arrays.stream(array);
//
//}
//

// using asList we can directly add elements int the arraylist which is fixed
// what i learn ?
// we need frist import the library of the stream = strame.Strame ;
// then create any list = List <String > lst = Array.asList ("jdi","jir","rgi");
// then create a strame of the list = Strame <String> mystream = lst.Stream();
// then for the array  = create array = String [] array = {"djj","djk","djkhj"};
//next create the array stream = Stream <String > ms =array.stream(arrray);

/*
This starter file shows two ways to create a Stream in Java.
First way calls .stream() directly on a List of fruit names.
Second way passes a normal String array into Arrays.stream() to turn it into a stream.
Also keeps my rough study notes at the bottom about stream syntax.
*/