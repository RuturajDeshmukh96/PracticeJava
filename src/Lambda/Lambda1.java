package Lambda; // package Lambda

interface Mdo { // interface with one method so lambda can use it
    int calcy (int p, int q); // method takes two ints p and q
}
public class Lambda1 { // class Lambda1 starts
    public  static void main (String [] args){ // main method entry point

        Mdo  addition = (p,q) -> (p+q); // lambda expression that adds p and q

        int b = 100; // storing 100 in b
        int c = 300; // storing 300 in c
        int r  = addition.calcy(b,c); // calulating sum by calling lambda method
        System.out.println(r); // printing the final result r


    }
}

/*
 * Simple lambda expression example using an interface named Mdo.
 * We write the logic of calcy inline as (p,q) -> (p+q) without a extra class.
 * In main, we pass 100 and 300 to addition.calcy and save the sum in r.
 * Then it prints 400 to the console as our final ans.
 */
