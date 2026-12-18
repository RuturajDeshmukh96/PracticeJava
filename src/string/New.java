package string; // package name for string practice

public class New { // class New declared here
    public static void main (String []  args ){ // main method starts program
        String name = ("i love coding "); // creating string varible name
        name = name.replace("love ", "Hate" ); // replacing "love " with "Hate" in strng
        System.out.println(name ); // printing updated string
    }
}

/*
 * This small file shows how the String replace method works in Java.
 * Since strings cannot change in place, replace makes a new string and saves it back in name.
 * It swaps out the word "love " for "Hate" inside the text.
 * Finally println prints the updated sentence to the console.
 */
