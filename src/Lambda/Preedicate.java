package Lambda; // package name
import java.util.function.Predicate; // importing Predicate functional interface
public class Preedicate { // class Preedicate starts
    public static void main(String [] args ) { // main method starts execution
        Predicate<Integer> Check = marks -> marks >= 35; // predicate lambda checks marks >= 35

        int sureshmarks = 51; // suresh marks variable
        int rammarks = 12; // ram marks variable


        boolean rampass = Check .test(rammarks); // testing rammarks with Predicate
        System.out.println(rammarks); // printing rammarks value (12)
        if ( rampass == true ){ // checking if rampass is true
            System.out.println("Ramesh is Pass"); // prints pass message

        }else { // runs if rampass is false
            System.out.println("Ramesh is fail"); // prints fail message
        }


        boolean issureshpass = Check.test(sureshmarks); // testing sureshmarks with same Predicate
        System.out.println(issureshpass); // printing boolean true


        if (issureshpass == true) { // checking suresh result
            System.out.println("Suresh Is Pass "); // prints pass for suresh
        }else { // else block if false
            System.out.println("Suresh Is Fail "); // prints fail for suresh
        }

    }
}

/*
 * Practice code using Predicate<Integer> with if-else conditions.
 * The lambda Check decides pass or fail based on marks >= 35 consept.
 * First it tests rammarks (12) and prints fail, then tests sureshmarks (51).
 * For Suresh it prints true and "Suresh Is Pass" on the consol.
 */
