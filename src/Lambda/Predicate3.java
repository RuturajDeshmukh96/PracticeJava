package Lambda; // package name
import java.util.function.Predicate; // importing Predicate interface
public class Predicate3 { // class Predicate3 defined here
    public static void main(String  [] arg ){ // main method entry point
        Predicate<Integer> check = marks -> marks >= 35; // rule: 35 or more means pass
        int rammarks = 5; // ram scored 5 marks
        int shammarks = 50; // sham scored 50 marks


        boolean isrampass = check .test(rammarks); // checking if ram passed
        boolean isshampass = check.test(shammarks); // checking if sham passed

        System.out.println(isrampass); // printing ram boolean result (false)

        if (isrampass == true){ // if condition checks ram result
            System.out.println("Ram is Pass the Exam..!"); // runs when true
        }else{ // else runs when false
            System.out.println("Ram is fail"); // prints fail message for ram
        }
        System.out.println(isshampass); // printing sham boolean result (true)
        if (isshampass == true ){ // checking if sham passed
            System.out.println("Shaam is Pass the Exam..!"); // prints pass message for sham
        }else { // else block if sham failed
            System.out.println("Sham is failed the exam.."); // prints fail statment
        }
    }
}

/*
 * This file uses one Predicate lambda to check two different students' marks.
 * Calling check.test returns a boolean for both rammarks (5) and shammarks (50).
 * Then if-else statments print readable pass or fail messages for each student.
 * It shows how a single Predicate rule can be reused multiple times.
 */
