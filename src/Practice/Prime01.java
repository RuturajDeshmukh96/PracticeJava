package Practice;

public class Prime01 {
public static void main (String [] args ) {
	int no = 15 ;
	boolean isprime = true ;
	
	if (no<1) {
		isprime = false ;
		
	}
	for (int i = 0 ; i< no;i++ ){
		
		if (i % 2==0) {
			isprime = false ;
		}
		
		
	}
	if (isprime ) {
		System.out.println("Prime Number :- ");
	}else {
		System.out.println("Not Prime Number : -");
	}
	
}
}
