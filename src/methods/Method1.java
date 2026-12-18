package methods; // belongs to methods package

public class Method1 { // public class declaration

    public static void Show(){ // static void method with no inputs
        System.out .println("Welcome..! to the calculation"); // prints welcome text

    }
    public static int  Cal(int a , int b){ // static method taking two ints and returning an int
        int result =  a + b ; // adding a and b and saving in result
        return result ; // retun the sum back to main
            }

            public static void main (String [] args ){ // main method where execution starts

               Show(); // calling Show() methd directly

               int answer = Cal(45 ,56); // calling Cal(45, 56) and storing returned sum in answer

               System.out.println(answer); // prints 101 to the console


            }
}

/*
 * Summary: This program practices splitting tasks into static helper methods inside a class.
 * Show() prints a welcome message, while Cal() takes two integers and returns their sum.
 * Inside main, both static methods are called directly without creating an object.
 * The sum returned by Cal(45, 56) is saved into answer and printed out.
 */
