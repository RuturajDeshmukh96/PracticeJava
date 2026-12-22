	package cyberSucess_javaTraining;
	import java.util.*;
	public class StudArray {
	
		public static void main (String [] args ) {
			
			List <Student1> s1 = new ArrayList <Student1>();
			
			s1.add(new Student1(101, "Aarav Sharma", "Pune", 1234567890, 1001, 85, 172, 28));
			s1.add(new Student1(102, "Priya Patel", "Mumbai", 1122334455, 1002, 92, 160, 27));
			s1.add(new Student1(103, "Rohan Deshmukh", "Nagpur", 1987654321, 1003, 78, 175, 19));
			s1.add(new Student1(104, "Sneha Joshi", "Nashik", 1020304050, 1004, 88, 165, 22));
			s1.add(new Student1(105, "Vikram Kulkarni", "Satara", 1543216789, 1005, 95, 180, 20));
			
			
			System.out.println("Students older than 25:");
			for (Student1  s : s1) {
			    if (s.age > 25) {
			        System.out.println(s.name + " "+ s.age);
			    }
			}
		}
	}
