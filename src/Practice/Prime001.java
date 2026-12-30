package Practice;
import java.util.Scanner ;
public class Prime001 {
	public static void main (String [] args) {
Scanner sc = new Scanner (System.in);
	int no = sc.nextInt();
	boolean isprime = true;
	
	if (no< 0) {
		isprime = false ;
	}
	
	for (int i = 1 ; i <= no ; i++) {
		if(no%i== 0) {
			isprime = false ;
		}
}
	if (isprime ) {
		System.out.println("Your Entered No is Prime : ");
	}else {
		System.out.println("Your Entered No is NOTPRIME : ");
	}
}}