package Practice;
import java.util.*;
public class Dupli_01 {
	public static void main(String[] args) {
		
	
Scanner  sc = new Scanner (System.in) ;
System.out.println("Enter size : ");
int n = sc.nextInt();
int arr[]= new  int [n];
System.out.println("enter "+ n + "   elements : ");
for (int i = 0 ; i< n ; i ++) {
	arr[i]= sc.nextInt();
}
System.out.println("Duplicate elemets are :   ");

for (int i = 0 ; i<arr.length;i++) {
	
	for (int j = i+1;j<arr.length;j++) {
		if (arr[i]==arr[j]) {
			
			System.out.println(arr[i]+ "   ");
		}
	}
}
System.out.println();
sc.close();
}
}