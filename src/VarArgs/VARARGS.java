package VarArgs; // package name

public class VARARGS { // class to add runs using varargs
    public static void Runs (int...score  ) { // int... lets us pass multiple scores

        System.out.println("checking the runs "); // prints heading

        int total = 0; // starting total at 0
        for (int p : score) { // lopp goes through each score
            total = total + p; // adding current score p to total

        }
        System.out.println(total); // printng final sum after loop ends
    }
        public static void  main(String [] args ){ // main method runs first

        Runs(22,33); // calling Runs with two scores 22 and 33





    }
}

/*
This simple program adds up integer scores passed into a varargs method named Runs.
A for-each loop goes through the score array and builds the sum inside total.
Unlike the other files, it waits until after the loop finishes to print the final total.
In main, it passes 22 and 33 to test the method.
*/
