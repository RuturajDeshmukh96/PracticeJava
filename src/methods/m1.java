package methods; // file is in methods package

public class m1 { // public class named m1

    public static void main (){ // overloaded static method with no parameters
        System.out.println("using thhe static method"); // prints static method message
    }

    public void Run(){ // non-static instance method (needs an objct to call)
        System.out.println("using the non-static method"); // prints non-static method message
    }

    public  static void main(String [] raje ){ // standard main method where Java starts

        m1.main(); // calling static main() directly using the class name m1
        m1 ram  = new m1(); // creating an object named ram to access non-static methd

        ram.Run(); // calling Run() using the ram object
    }
}

/*
 * Summary: This program shows the difference between calling a static method and a non-static method.
 * Static methods like m1.main() belong to the class and can be called directly with the class name.
 * Non-static methods like Run() belong to an object, so we first make an m1 object (ram).
 * It also shows that main() itself can be overloaded with a no-argument version.
 */
