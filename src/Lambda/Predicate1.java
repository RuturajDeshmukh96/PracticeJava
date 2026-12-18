package Lambda; // package declaration
import java.util.function.Predicate; // importing built-in Predicate interface
public class Predicate1 { // class Predicate1 starts
    public static  void main (String [] arg ){ // main method
        Predicate<Integer>pass = marks -> marks >= 35 ; // predicate checks if marks are 35 or more

        int sureshmarks = 40 ; // varible storing suresh marks

        boolean issureshpass = pass.test(sureshmarks); // running predicate test method, returns true/false
        System.out.println(issureshpass); // printing true becuase 40 >= 35
    }
}

/*
 * Intro to Java's built-in Predicate functional interface using a lambda.
 * Predicate takes one input and always gives back a boolean (true or false).
 * Here pass checks whether marks are >= 35 for passing an exam.
 * Since sureshmarks is 40, pass.test prints true.
 */
