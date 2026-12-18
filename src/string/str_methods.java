package string; // package name

public class str_methods { // class str_methods starts
    public static void main  (String [] args ){ // main method entry point

        String name = "RUTURAJ DESHMUKH    "; // string with extra spaces at the end
        String word = "   Sveri's collage of engineering pandharpur"; // string with spaces at start

        int a = name.length(); // counting total characters in name including spaces

        String value = name.toLowerCase(); // converting all letters in name to lowercase

        String  b  =  word.toUpperCase(); // converting all letters in word to uppercase

        System.out.println(name); // printing original name strng

        System.out.println(value); // printing lowercase version

        System.out.println(b); // printing uppercase version

        System.out.println(word.trim()); // trim removes leading and trailing spaces

        System.out.println(a); // printing length of name

        System.out.println(name.substring(8)); // taking part of string starting at index 8
        System.out.println(word.substring(3,18)); // taking characters from index 3 up to 17
        System.out.println(name.replace('J','V')); // replacing char J with V in name
    }
}

/*
 * Practice file covering common built-in String methods in Java.
 * It tries out length, toLowerCase, toUpperCase, trim, substring, and replace.
 * Notice how each methd returns a new value without changing the original string.
 * Everything gets printed line by line so we can see how each method behaves.
 */