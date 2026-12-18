package Practice; // Practice package

public class VARARGS1 { // class VARARGS1
     static void Raw (int...price){ // varargs method accepting any number of int argumnts
         System.out.println("this is printing the VARARGS!"); // prints heading message

         int total = 0 ; // variable to add up prices

         for (int R : price ){ // for-each lopp goes through each price passed in
             total = total + R ; // adding current price R to total
     System.out.println(price.length + total ); // prints count of items plus running total
         }
    }
    public static void main (String [] args ){ // main method starts program

          VARARGS1.Raw(11,22,33); // calling static method with class name and 3 numbers
          Raw(969,99,66); // calling static method directly with 3 numbers

          Raw(90,99); // calling same method with just 2 numbers
    }
}

/*
 * This program practices varargs (variable arguments) using int...price.
 * Varargs lets one method take 2, 3, or any number of int values like an array.
 * Inside Raw, a for-each loop adds each value into total and prints price.length + total.
 * In main, we call Raw multiple times with different counts of numbers.
 */
