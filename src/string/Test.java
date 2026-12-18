package string; // package name



public class Test { // class Test starts here
    public static void main (String []  args ){ // main method where program runs
        String name = ("i love coding "); // storing text inside String varible name
        name = name.replace("love ",   "Hate" ); // replacing substring "love " with "Hate"
        System.out.println(name ); // printing the changed string
        System.out.println("run"); // printing run to confirm end of methd
    }
}
// testing some shit

/*
 * Quick test program practicing String replace and basic console output.
 * First it creates a string "i love coding " and swaps "love " for "Hate".
 * Assigning it back to name updates the reference to the new string.
 * Then it prints the modified string and "run" on the next line.
 */