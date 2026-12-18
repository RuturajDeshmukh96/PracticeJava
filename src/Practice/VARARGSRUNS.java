package Practice; // Practice package declaration
import java.util.*; // importing java.util for Scanner
public class VARARGSRUNS { // class VARARGSRUNS
   static void CountRuns (int...runs){ // varargs methd that accepts any count of cricket runs
       System.out.println(" this is priting counting the  runs "); // prints start message

       int total  = 0 ; // variable to store running total of runs
       for (int Count : runs ){ // loop runs once for every run value passed
           total = total + Count ; // calulating cumulative runs so far
           System.out.println( total ); // prints total after each ball

       }
   }
  public static void main (String [] raje ) { // main method starts here

       System.out.println("this is printing the runs counnting" ); // prints intro line
  Scanner scan = new Scanner (System.in); // creating Scanner for user input
  System.out.println("enter the frist over runs "); // asking user to enter runs
     int runs = scan.nextInt(); // reading one int from user
       CountRuns (1,2,3,6,0,3); // calling CountRuns with 6 ball scores
       CountRuns(6,5,4,3,2,1); // calling CountRuns for second over
       CountRuns(4,3,2,1,2,4); // calling CountRuns for third over
       CountRuns(0); // calling CountRuns with just 1 value
  }// this is now showing the user input also
}

/*
 * This file practices Java varargs by totaling cricket runs per over.
 * CountRuns(int...runs) takes any number of integers and adds them in a for-each loop.
 * Main also creates a Scanner to take an integer input from the user first.
 * Then it calls CountRuns four times with 6 numbers or 1 number to show flexible arguments.
 */

