package Practice;
import java.util.Scanner; 
import java.util.Stack ;
public class Stack_Prac {
public static void main (String [] args ) {
	Scanner sc = new Scanner (System.in) ;
		Stack <Integer> s = new Stack <>();
		int choice ;
	do {
		System.out.println("-----------Menu-----------");
		System.out.println("Push");
		System.out.println("Remove");
		System.out.println("Check Top ele");
		System.out.println("Exit");
		choice =  sc.nextInt();
	switch (choice ) {
	case 1 : System.out.println("Enter a element to add : ");
	int ele = sc.nextInt();
	s.push(ele);
	System.out.println(s);
	break ;
	case 2: if(s.isEmpty()) {
		System.out.println("Stack is Epmty!!!");
	}else {
		s.pop();
		System.out.println("Stack after POP"+s );
	}break ;
	case 3 : if (s.isEmpty()) {
		System.out.println("Stack is Epmty!!!");
	}else {
		System.out.println("Last element = " + s.peek());
	}
	break ;
	case 4 : System.out.println("Terminated ");
	System.exit(0);
	break ;
	default : System.out.println("Invalid Input From User : ");
	}
	}while(true );
}
}
