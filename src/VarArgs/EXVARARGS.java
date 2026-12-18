package VarArgs; // package name

public class EXVARARGS { // class practicing varargs loop
    public static void Runs (int... score ){ // method taking any number of int scores
        System.out.println("lets check the runs "); // printing message
        int total =0 ; // starting total at 0
        for (int r : score ){ // for-each loop picks each score value
            total  = total = r ; // sets total to current value r (typo in code instead of +)
            System.out.println(total ); // printng total on each step
        }
    }
    public  static void main (String []  args){ // main method starts here
        Runs(515,545); // calling Runs with 2 integer arguments
    }
}

/*
This small programe practices passing multiple integers into a varargs method called Runs.
It loops over the score parameter using a for-each loop and prints total on every step.
Note that total = total = r just assigns r rather than adding, which is a nice debugging catch.
Good basic example for testing varargs syntax in Java.
*/
