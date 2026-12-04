package _Begin_;
import java.util.Scanner;

public class D2A {

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int z = sc.nextInt();
        int a = 1 ;


        if (z < 10 ){
            System.out.println("Error");
        }else {
            for (int i = 1; i <= z; i++) {
                a = a * i;
            }
        }



        System.out.println(a);
    }
}
