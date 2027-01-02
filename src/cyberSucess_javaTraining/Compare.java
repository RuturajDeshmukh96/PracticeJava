package cyberSucess_javaTraining;

public class Compare {
	
	public static void main (String [] args ) {
		
		int arr[] = {11,22,11,22,33,44,32,34,};
		
		for (int i = 0 ; i< arr.length; i++) {
			for (int j = i+1   ; j < arr.length;j++) {
				
				if ( arr[i]==  arr[j]) {
					System.out.println(arr[i]);
					break ;
					
				}
			}
		}
	}

}
