package Lambda; // package name
import java.util.function.Predicate; // importing Predicate from java.util.function
public class Predicate2 { // class Predicate2 begins
    public static void main(String [] ags ){ // main method starts program

        Predicate<Integer> CheckPass = marks -> marks > 35; // lambda returns true if marks is above 35
        int rammarks = 2; // variable storing ram marks as 2

        boolean isrampass = CheckPass.test(rammarks ); // calling test methd on rammarks
        System.out.println(isrampass); // prints false since 2 is not > 35
    }
}

/*
 * Another small Predicate example checking student pass status.
 * CheckPass holds a lambda rule that marks must be greater than 35.
 * We test rammarks which is only 2, so CheckPass.test returns false.
 * The boolean result gets printed to show the check failed.
 */
