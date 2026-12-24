package _Begin_;

public class Prime {
public static void main (String [] args ) {
	
	int no = 15 ;
	boolean isprime = true ;
	
	if (no <=1  ) {
		isprime = false ;
	}
	
	for (int i = 2; i<=no ; i++ ) {
		if (no % i   == 0 ) {
			isprime = false;
			break ;
		}
	}
		if(isprime) {
			System.out.println("Prime Number : ");
		} else {
			System.out.println("Not a Prime Number : ");
		}
	}

}
