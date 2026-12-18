package methods; // package declaration

public class Meth { // public class named Meth



    public static void Showmessage (){ // static void method that prints a welcome message
        System.out.println("Welcome in the calculator "); // prints welcome line

    }
    public static int Multiply( int num1 ,int num2){ // static method that multiplies two ints and returns ans
        int answer = num1 * num2 ; // calulating multiplication and storing in answer varible
 return answer; // sending answer back to caller
    }


    public static void  main (String [] args ){ // main method where program begins

        Showmessage(); // calling Showmessage method directly since it is static

       int myresult= Multiply (8,2); // calling Multiply with 8 and 2, saving returned value in myresult
       System.out.println("The Multiplication of given values are " + myresult); // prints the final ans

    }
}

/*
 * Summary: This file shows how to write void and return-type static methods in a simple calculater.
 * Showmessage() has void return type so it just prints a greeting and returns nothing.
 * Multiply() takes two integers, multiplies them, and returns the integer answer back to main.
 * In main, we call both methods and print the returned result stored in myresult.
 */