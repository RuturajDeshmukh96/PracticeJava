package DSA; // package declaration

// class to compare two integer numbers
public class Comp {
    // main method where programe starts
    public static void main (String[] args){
        int a = 56; // first number
        int b = 89; // second number
        // checking if a and b have equal value
        if(a == b){
            System.out.println("same"); // runs if both are equal
        }else{ // runs if they are different
            System.out.println("not same"); // prints not same
        }
    }
}

/*
 * This small file checks whether two numbers are equal or not.
 * It stores 56 in a and 89 in b as int varibles.
 * The if statment uses == operator to compare both values.
 * Since 56 is not equal to 89 it goes to else and prints "not same".
 */
