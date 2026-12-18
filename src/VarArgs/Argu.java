package VarArgs; // package name for varargs practice

public class Argu { // class to learn variable-length arguments


    int runs; // instance varible (not used inside static method)

    static void done(int... runs) { // int... lets us pass any number of int arguments like an array
        int total = 0; // variable to hold sum of all passed numbers
        for (int d : runs) { // for-each lopp adds every passed number
            total = total + d; // adding current number to total
        }
        System.out.println(runs.length); // printing how many arguments were passed
        System.out.println(total); // printing sum of all arguments
    }
    public static void main(String[] args) { // main method starts here
        //  New n = new New();
        done(12, 23, 21, 12, 32, 31); // calling done with 6 numbers
        done(11, 22, 33, 77,55,44); // calling done again with another 6 numbers
    }
}

/*
This program shows how Java varargs (int...) work in a static method.
The done method accepts any count of integer values and treats them like an array.
Inside, it loops through all values to find their total sum and also prints runs.length.
In main, we call done twice with multiple comma-separated arguments.
*/
