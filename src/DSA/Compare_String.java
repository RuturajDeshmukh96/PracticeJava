package DSA; // package name

// class to compare two String values
public class Compare_String {
    // main method starts running the code
    public static void main (String [] args){
        String  name1 = "5"; // first string varible
        String name2 = "55"; // second string variable
        // compareTo returns 0 when both strings are exact match
        if (name1.compareTo(name2)==0){
            System.out.println("Both Strings are same "); // prints if equal
        }else { // runs when strings do not match
            System.out.println("both strings are not same "); // prints not same
        }
    }
}

/*
 * This programe compares two strings using the compareTo() method.
 * Unlike numbers, strings should not be compared with == so we use compareTo.
 * If compareTo() gives 0 it means both strngs have identical characters.
 * Here "5" and "55" are different so it prints "both strings are not same".
 */
