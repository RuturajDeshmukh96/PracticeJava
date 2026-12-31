package Practice;
import java.util.Scanner ;
public class ArmStrong_02 {
public static void main (String [] args) {
	Scanner sc = new Scanner (System.in);
	
	int num = sc.nextInt();
	int original = num ;
	int sum = 0 ;
	
	while (num > 0) {
		int rem = num % 10 ;
		sum = sum+ (rem*rem*rem);
		num = num/10;
		}
	
	if (sum==original) {
		System.out.println("Arm");
	}else {
		System.out.println("Not prime ");
	}}
}

