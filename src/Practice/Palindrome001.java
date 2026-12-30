package Practice;
import java.util.Scanner ;
public class Palindrome001 {
public static void main (String [] args) {
	Scanner sc = new Scanner (System.in) ;
		
	int num = sc.nextInt();
	
	int rev = 0 ;
	int ori = num;
	while (num > 0) {
		int rem = num% 10 ;
		
		rev = rev *10 + rem ;
		
		num= num/10;
	}
	if (rev == ori) {
		System.out.println("Palindrome Number : ");
	}else {
		
		System.out.println("Not a Palindrome Number : ");
	}
}
}