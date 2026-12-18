package Practice; // package declaration

public class L2 { // class L2
    public static void main(String[] args) { // main method starts
        // loop runs from 0 to 10
        for (int i = 0; i <= 10; i++) {
                // checkng if remander after dividing by 2 is 0
                if (i % 2 == 0) {
                    System.out.println(i +" "+ "Even"); // prints number and Even
                }else { // runs when remainder is not 0
                    System.out.println(i +" " +"Odd"); // prints number and Odd
                }
            }
        }

}
/*
 * This program checks whether numbers from 0 to 10 are even or odd.
 * It runs a for loop from 0 to 10 and uses % (modulo) to find the remander.
 * When i % 2 == 0, it prints Even; otherwise the else part prints Odd.
 * Simple practice for combining loops and if-else checkng.
 */