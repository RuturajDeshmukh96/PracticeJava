package cyberSucess_javaTraining;

public class Rev {
    public void check (int n) {
        if (n == 5) System.out.println("Five");
        else System.out.println("Hive");
    }
    public static void main (String [] args ) {
        Rev d = new Rev();

        for (int i = 1; i <= 10; i++) {

            d.check(i);
        }

        System.out.println("This is revison : ");
    }
}
