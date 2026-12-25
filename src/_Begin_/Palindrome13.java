package _Begin_;
public class Palindrome13 {
	public static void main (String [] args ) {
		int no = 123021 ;
		int rev = 0 ;
		int original = no ;
		
		while (no !=0) {
			int rem = no % 10 ;
			rev = rev *10+rem;
			no=no/10;	
		}
		System.out.println("The given Number : "+ rev + "  ");
		
	if (rev == original ) {
		System.out.println("Is Palindrome :");
		
	}else {
		System.out.println("Is Not a Palindrome : ");
	}
	}
}
	
	

