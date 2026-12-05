package Practice;

public class L1 {
   public  static void main(String [] args) {
        int sum = 0;
        int fact = 1;
        for (int i = 1; i <= 10; i++) {

            fact = fact * i;
            sum = sum + i;


        }

        System.out.println(sum );
        System.out.println(fact);
    }

}
