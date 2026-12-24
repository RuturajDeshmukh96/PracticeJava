package _Begin_;

public class Prime14 {
	public static void main (String [] main ) {
int num = 15 ;
boolean isprime = true ;

if (num < 1 ) {
	isprime = false ;
}
for (int i = 2 ; i < num ; i ++) {
	if (num % i ==0) {
		isprime= false ;
	}
}

if (isprime ) {
	System.out.println("Prime");
}else {
	System.out.println("Not Prime : ");
}
}
}