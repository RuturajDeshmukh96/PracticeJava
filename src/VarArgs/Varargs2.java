package VarArgs; // package name

public class Varargs2 { // class practicing calling static varargs method

    static void Run(int... score ){ // static varargs methd accepting any number of ints
        System.out.println("this is the exapmle of the varargs "); // prints label

        int total = 0 ; // varible to store running sum
        for (int R : score ){ // for-each loop picks every value in score
            total = total + R; // adds current value R into total
            System.out.println(score.length + total ); // prints array length + current total
            System.out.println(total ); // prints just the current total
        }
    }
    public static void main (String [] ars){ // main method starts here

        Run(33,11); // calling Run directly with 2 ints
        Run (56,66,66,6655,42,2); // calling Run with 6 ints
        Varargs2.Run(77,56,99,87); // calling Run using class name Varargs2
        Run(78,5); // calling Run again with 2 ints
    }
}

/*
This file practices calling a static varargs method both directly and with the class name.
The Run method takes int... score and sums up all numbers inside a for-each loop.
On each iteration, it prints both (length + total) and total by itself.
Shows how flexible varargs are across calls with 2, 4, or 6 numbers.
*/
