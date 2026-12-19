package _Begin_;

public class Fab1 {
    public  static void main (String [] args){

        int fab = 0 ;
        int fab1= 1 ;

        System.out.print(fab+" "+ fab1);
        int times =  10 ;
        for (int i = 0 ; i <=times ; i ++){

         int    sum  = fab+fab1;
            System.out.print(","+sum);

            fab = fab1;
            fab1 = sum;
        }





    }
}
