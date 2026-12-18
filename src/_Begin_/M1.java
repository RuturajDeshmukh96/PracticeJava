package _Begin_; // package name

public class M1 { // class M1 for loop addition practice
    static void main() { // main methd where execution starts

 int x = 10 ; // starting x with value 10
// int y = 0 ;

 for (int i = 0  ; i < 10 ; i++){ // loop runs for i from 0 to 9

     x = i+ x; // adding i into x each time
     System.out.println(x); // printng the updated value of x in each step
 }
        //System.out.println(x);
}
}

/*
 * Main concept: Updating a variable inside a for loop.
 * This programe starts x at 10 and loops i from 0 to 9,
 * adding i to x during every loop turn.
 * After each addition, it prints the new value of x.
 */