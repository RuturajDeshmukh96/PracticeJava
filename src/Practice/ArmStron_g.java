package Practice;
import java.util.Scanner ;
public class ArmStron_g {
public static void main(String[] args) {
	Scanner sc = new Scanner (System.in);
	int num = sc.nextInt();
	int sum = 0;
	int original = num ;
	
	while (num > 0) {
		int rem = num% 10 ;
		sum= sum+(rem*rem*rem);
		num =  num/10;
	}
	if (sum==original) {
		System.out.println("ArmStrong ");
	}else {
		System.out.println("Not ");
	}
}
}
