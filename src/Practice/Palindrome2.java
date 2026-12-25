package Practice;

public class Palindrome2 {
    public static void main (String [] arg ){

        int num = 121 ;

        int rev = 0 ;

        int original = num ;

        while(num != 0){

            int rem = num % 10 ;

            rev = rev * 10 + rem;

            num = num / 10;

        }
        if (rev  == original){
            System.out.println("Palinrome");

        }else{
            System.out.println("Not Palindrome : ");
        }

    }
}
