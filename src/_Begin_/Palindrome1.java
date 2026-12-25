package _Begin_;

public class Palindrome1 {
public static void main (String [] args ) {
	
	int num =   12121 ;
	
	int rev =  0 ;
	
	int original = num ;
	while (num != 0) {
		
		int rem = num % 10 ;
		
		rev = rev * 10 + rem ;
		
		num = num/10;
		
		
		
	}
	
	if (rev == original ) {
		System.out.println("The number is palindrome :    " + original );
	}else {
		System.out.println("The number is not palindrome :     " + original );
	}
	
}
}
