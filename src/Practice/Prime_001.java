package Practice;
import java.util.Scanner ;
public class Prime_001 {
	public static void main (String [] args ) {
Scanner sc = new Scanner (System.in);

System.out. println("Enter Your Number To Check Prime Or Not ");

int num = sc.nextInt();

boolean isprime = true ;

if (num < 1) {
	isprime = false ;
}
for (int i = 2 ; i < num ; i ++) {
	if (num%i == 0 ) {
		isprime = false ;
	}
}
if (isprime ) {
	System.out.println("Prime:");
}else {
	System.out.println("Not ");
}

	}
}
