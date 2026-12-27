package Practice;
import java.util.Scanner ;
public class Palindrome1 {
public static void main (String [] args ) {
	Scanner scan = new Scanner (System.in);
	System.out.println("Enter Your Number to Check Palindome OR Not : ");
	
	int num = scan.nextInt();
	
	int rev = 0 ;
	
	int original = num ;
	
	while (num != 0) {
	
			int rem = num % 10 ;
			rev = rev * 10 + rem ;
			num = num / 10;
		}
if (rev == original ) {
		System.out.println("Your Entered Number Is Palindrome : ");
	} else {
		System.out.println("Your Entered Number Is Not A Prime Number : ");
	}
}
}
