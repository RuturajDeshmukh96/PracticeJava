package Practice;

public class ArmStrongNew {
public static void main(String[] args) {
	int number = 153 ;
	int sum = 0 ;
	int ori = number ;
	while (number != 0) {
		int rem = number % 10 ;
		sum = sum +(rem*rem*rem);
		number = number /10;
	}
	if (sum== ori) {
		System.out.println("ArmStrong");
	}else {
		System.out.println("Not Arm :");
	}
}
}
