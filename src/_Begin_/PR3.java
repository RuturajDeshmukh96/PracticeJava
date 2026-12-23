package _Begin_;

public class PR3 {
    public static void main (String [] args ){

        int num = 15 ;

        boolean isprime = true ;

        for(int i = 2 ; i < num ; i ++){
            if (num%i==0){
                isprime = false ;
            }
        }

        if (isprime){
            System.out.println("Prime Number ");
        }else {
            System.out.println("Not a prime number : ");
        }

    }
}























