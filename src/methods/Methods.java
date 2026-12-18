package methods; // package declaration

public class Methods{ // public class named Methods

    public static void main(String[]args){ // main method where program starts

  Methods ob1= new Methods(); // creating an objct of Methods because add() is non-static
       ob1. add(10,20); // calling add(10, 20) once (returned value is not saved here)
       int addition = ob1.add(10,20); // calling add(10, 20) again and storing result in addition varible
       System.out.println(addition); // printing the stored sum (30)

    }

    public int add(int a, int b){ // non-static method taking two ints and returning an int

        return a+b; // adds a and b and sends the result back
    }
}

/*
 * Summary: This file shows how to call a non-static method with a return value.
 * Because add(int a, int b) is not static, we first create an object ob1 of Methods class.
 * Calling ob1.add(10, 20) returns 30, which we save in the addition variable and print.
 * Notice the first call without saving the return value still runs, it just ignores the output.
 */