package _Begin_;

public class EvenOdd {
	public static void main (String [] args ) {
		
		int arr[] = {1,2,11,22,54,34,53};
		
		for (int i = 0 ; i <arr.length; i ++) {
			
			if (i%2==0) {
				System.out.println(arr[i] + "    Even Number : - ");
			}else {
				System.out.println(arr[i]+ "     Odd Number :- ");
			}
		}
	}

}
