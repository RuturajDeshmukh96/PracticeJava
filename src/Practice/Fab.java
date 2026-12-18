package Practice;

public class Fab {
    public static void main (String [] args ){

        int a = 0;
        int b = 1;

        System.out.print(a+","+b);

        int times = 10 ;

        for (int i = 0 ; i<= times; i++){
            int sum = a + b;
            System.out.print(","+ sum);

            a = b ;
            b = sum;
        }




    }
}
