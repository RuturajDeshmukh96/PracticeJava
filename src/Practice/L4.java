package Practice;

public class L4 {
    public static void main(String[] args) {
        for (int i = 0; i <= 100; i++) {
            if (i > 5) {
                if (i % 2 != 0) {
                    System.out.println(i + " " + "Odd");
                } else {
                    if (i %  2 == 0) {
                        System.out.println(i + " " + "Even");
                    }
                }
            }
        }
    }
}