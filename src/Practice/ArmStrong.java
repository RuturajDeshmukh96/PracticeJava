package Practice;

public class ArmStrong {
    public static void main (String [] agrs){

        int n = 145;
        int original = n ;
        int count = 0;
        int sum = 0 ;

        int temp = n ;
        while (temp>0){
            count = count + 1 ;
            temp = temp/10 ;

        }

        while (n>0){
            int digit = n%10;
            sum = sum+(int )Math.pow(digit,count);
            n = n/10;
        }
        if (sum==original){
            System.out.println("Arm NO: ");
        }else{
            System.out.println("No arm number ");
        }
    }
}
