package Lambda; // package name for lambda practice files

interface Mod{ // functional interface with one abstract method
    int  calculation (int a, int b); // takes two ints and returns an int
}
public class Lambda { // main class Lambda starts here
    public static void main (String [] args ){ // main method where program runs

        Mod addition = (a,b) -> (a+b); // lambda for adding two numbers
        Mod multi =(a,b) -> (a*b); // lambda for multiplying two numbers
        Mod sub = (a,b) ->(a-b); // lambda for subtracting two numbers


        int x = 10; // first number x = 10
        int y = 100; // second number y = 100


        int  result  = addition.calculation(x,y); // calling addition lambda
        System.out.println(result); // printing addition ans
          int  result1  = multi.calculation(x,y); // calling multiplication lambda
        System.out.println(result1); // printing multiplication ans
          int  result2  = sub.calculation(x,y); // calling subtraction lambda
        System.out.println(result2); // printing subtraction ans


    }
}

/*
 * This file shows how lambda expressions work with a custom interface.
 * Mod has one methd calculation, so we can write short lambdas for add, mul, and sub.
 * Then we pass x and y into each lambda and store the retun values.
 * Finally it prints all three math results on the screen.
 */
