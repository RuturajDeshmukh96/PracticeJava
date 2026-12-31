package Practice;
import java.util.Scanner ;
public class Practice_Prime {

	public static void main (String [] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a Number to Check Prime Or  Not Prime :  ");
		int num = sc.nextInt();
		boolean isprime = true ;
		
		if (num < 0 ) {
			isprime = false ;
		}
		for (int i = 0 ; i <num ; i++) {
			if (num% 2 == 0) {
				isprime = false ;
			}
		}
		
		if (isprime ) {
			System.out.println("Enterd Number is Prime : ");
		}else {
			System.out.println("Enterd Number is NotPrime : ");
		}
	}
	
	
}
