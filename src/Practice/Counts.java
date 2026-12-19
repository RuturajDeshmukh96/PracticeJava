package Practice;

public class Counts {
    public static void main (String [] args ) {

        int n = 156  , count = 0;

        while (n > 0) {


            count = count + 1;
            n = n / 10;
        }
        System.out.println("No.of digits : "+count);
    }
}
