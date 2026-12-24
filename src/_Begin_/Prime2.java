package _Begin_;

public class Prime2 {
public static void main (String [] srgs) {
	
	boolean isprime = true ;
	
	for (int num = 0 ; num<= 10 ; num ++) {
		if  (num <0) {
continue ;
		}
	
	 
	for (int i = 2 ; i<num ; i++ ) {
		if (i % 2 == 0 ) {
			isprime = false ;
		}
	if (isprime )
	System.out.println(num);
}
}
}}