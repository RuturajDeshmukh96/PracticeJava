package Practice; // Practice package

public class Tst { // class Tst
    static void main() { // static main method without args
        int num1 = 10 ; // first integer variable set to 10
        int num2 = 20 ; // second integer variable set to 20
        if (num1 + num2 >= 50){ // checking if additon of num1 and num2 is 50 or more
            System.out.println("hurrayy"); // prints hurrayy if sum is >= 50
        }else { // else statment runs because 10 + 20 is 30 which is less than 50
            System.out.println("nope "); // prints nope
        }
    }
}

/*
 * This small program practices an if-else condition with basic addition.
 * It stores 10 and 20 in num1 and num2, then checks whether their sum is at least 50.
 * Since 10 + 20 equals 30, the condition is false so the else branch runs.
 * As a result, it prints nope to the screen.
 */
