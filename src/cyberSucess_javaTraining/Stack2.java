package cyberSucess_javaTraining;


	
	import java.util.Scanner;
	import java.util.Stack;

	public class Stack2 { 

		public static void main(String[] args) {

			Scanner sc = new Scanner(System.in);
			Stack<Integer> s = new Stack<Integer>();

			int choice;

			do {
				System.out.println("=========== Menu ============");
				System.out.println("1. Add element");
				System.out.println("2. Remove element");
				System.out.println("3. Check stack top ");
				System.out.println("4. Exit");
				System.out.println("Enter your choice:");
				choice = sc.nextInt();

				switch (choice) {
					case 1:
						System.out.println("Enter element to add: ");
						int n = sc.nextInt();
						s.push(n);
						System.out.println("After adding, the stack content is: ");
						System.out.println(s);
						break;

					case 2:
						if (s.isEmpty()) {
							System.out.println("Stack empty!");
						} else {
							s.pop();
						}
						System.out.println(s);
						break;

					case 3:
						if (s.isEmpty()) {
							System.out.println("Stack empty!");
						} else {
							System.out.println("Stack top is: " + s.peek());
						}
						System.out.println(s);
						break;

					case 4:
						System.out.println("Program terminated!");
						System.exit(1);

					default:
						System.out.println("Invalid input!");
				}
			} while (true);

		}
	}


