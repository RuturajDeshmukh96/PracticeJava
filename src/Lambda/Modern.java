package Lambda; // package name

interface Cal { // interface Cal with single abstract method
    int calculation (int a  , int b ); // accepts two int paramter values
}

public class Modern{ // class Modern begins
public static void main (String [] args ){ // main method where execution starts

    Cal  addition = (a ,b) ->  a+b; // lambda for addition without curly braces
    Cal Multiplication = (a,b) -> a *b ; // lambda for multiplication

int x = 10 ; // variable x set to 10
int y = 20 ; // variable y set to 20

int  add = addition.calculation(x,y); // calling addition lambda with x and y
System.out.println(add); // printng sum

int mul = Multiplication.calculation(x,y); // calling Multiplication lambda with x and y
System.out.println(mul); // printing product

}
}

/*
 * This programe uses Java lambda syntax for basic arithmetic operations.
 * Interface Cal defines calculation(a, b), and two lambdas give it add and multiply logic.
 * Inside main, x=10 and y=20 are passed to both lambdas one by one.
 * Both results (30 and 200) are printed out cleanly.
 */
