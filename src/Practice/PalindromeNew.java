package Practice;

public class PalindromeNew {
public static void main(String[] args) {
	int number = 1211;
	int rev = 0 ;
	int ori = number ;
	
	while (number > 0 ) {
		int  rem =number % 10 ;
		rev = rev * 10 + rem ;
		number = number / 10 ;
	}
	if (rev== ori) {
		System.out.println("Palindrome :");
	}else {
		System.out.println("Not palindrome : ");
	}
}
}
