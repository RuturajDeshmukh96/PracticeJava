package Practice; // Practice package declaration
public class What1{ // class What1

    public static void main(String[]args){ // main method starts program

        operation("add"); // calling operation with "add" strng
        operation("minus"); // calling operation with "minus"
        operation("multiply"); // calling operation with "multiply"
        operation("done"); // calling operation with invalid option "done"

    }
    public static void operation(String opp){ // method that picks math action based on String paramter
        if(opp.equals("add")){ // checks if opp matches "add"

            add(10,400); // calls add method with 10 and 400
        }
        else if(opp.equals("multiply")){ // checks if opp matches "multiply"

            multi(400,1000); // calls multi method with 400 and 1000
        }
        else if(opp.equals("minus")){ // checks if opp matches "minus"

            minus(100,3029); // calls minus method with 100 and 3029

        }
        else{ // runs when opp does not match any valid option
            System.out.println("invalid opperation"); // prints invalid message
        }


    }
    public static void add(int a,int b){ // helper method to add two numbers

       System.out.println(a + b); // prints sum of a and b
    }
    public static void minus(int a ,int b){ // helper method to subtract b from a

        System.out.println(a - b); // prints difference
    }
    public static void multi(int a ,int b){ // helper method to multiply two numbers

        System.out.println(a * b); // prints product
    }
}//

/*
 * This program practices breaking tasks into small static helper methods.
 * Main calls operation() with strings like "add", "minus", "multiply", and "done".
 * Inside operation(), an if-else-if chain uses .equals() to route to add, minus, or multi.
 * For "done", none of the conditions match so the else block prints invalid opperation.
 */