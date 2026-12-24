package _Begin_;

public class PalindromeP {

	public static  void main (String [] args ) {
		int no = 121 ;
		
		int rev = 0 ;
		
		int original = no ;
		while (no !=0) {
			
			int rem = no % 10 ;
			
			rev = rev * 10 + rem ;
			
			no = no / 10 ;
			
			
			
		}
		System.out.println(rev + "  This is  - "+ " ");
	
	if  (rev == original  ) {
		System.out.println("Palindrome ");
	}else {
		System.out.println("   Not Palindrome ");
	}}
	}
	
	
	
	
	

