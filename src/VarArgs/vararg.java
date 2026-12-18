package VarArgs; // package name

public class vararg { // class to test varargs with different argument counts

    public static void Rub(int...price ) { // varargs paramter collects all passed ints into an array
        System.out.println("This is printing the vararg example "); // prints intro line

        int total = 0; // varible to keep sum of prices

        for (int p : price) { // looping over each price in the varargs array
            total = total + p; // adding p into total
            System.out.println(price.length + total); // printing count + running total together
        }
    }

public static void main (String [] raaj ){ // main method starts execution

        Rub(12); // calling Rub with 1 argument

        Rub (45); // calling Rub with 1 argument

  Rub(11,22,33,55,66,77,8); // calling Rub with 7 arguments
  Rub (9,90,86,7,8,6,5); // calling Rub with another 7 arguments
        }


}

/*
This file shows why varargs are handy when you don't know how many inputs will be passed.
The Rub method takes int... price, so main can call it with 1 number or 7 numbers.
Inside the method, a for-each loop adds each price to total and prints length plus total.
Nice hands-on practice for flexible method parameters.
*/
