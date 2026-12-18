import java.util.*; // importing scanner and other utility classes
public class Fact_1 { // main class for factorial program
    public static int  Run(  ) { // static method that takes input and returns factorial
        Scanner scan = new Scanner(System.in); // creating scanner objct to take input from user

        int n = scan.nextInt(); // reading integer number from user
        int fact = 1 ; // varible to store factorial result starting from 1


        // loop runs from n down to 1 calulating the product
        for (int i  = n ; i >=1 ; i--){
            fact = fact * i ; // multiplying current value of i into fact
        }
        return fact; // sending back the final factorial value
    }

    public static void main(String[] args) { // main method where program starts
        System.out.println(Run()); // calling Run and printing the returned factorial
        Run(); // calling Run one more time without printing
    }
}

/*
 * Summary: This program finds the factorial of a number entered by the user.
 * It uses a Scanner inside a static method called Run() to read the input n
 * and a for loop going backwards from n to 1 to multiply all numbers together.
 * In main, the Run method is called twice, printing the answer the first time.
 */
