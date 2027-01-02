package Practice;

public class PrimeNew {
public static void main(String[] args) {
	int number = 3;
	boolean isprime = true ;
	
	if (number <=1 ) {
		isprime = false ;
	}
	
	for  (int i = 2 ; i <number ; i++) {
		if(number % i ==0) {
			isprime = false;
		}
	}
	if (isprime ) {
		System.out.println("Prime");
	}else {
		System.out.println("Not Prime ");
	}
}
}
