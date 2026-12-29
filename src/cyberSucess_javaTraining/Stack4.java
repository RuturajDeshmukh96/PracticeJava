package cyberSucess_javaTraining;
import java.util.Scanner ;
import java.util.Stack ;

public class Stack4 {
public  static void main (String [] args ) {
	
	Scanner sc = new Scanner (System.in);
	Stack <Integer> s = new Stack <>();
	int choice ;
	
	do {
		System.out.println("--------------- Menu --------------");
		System.out.println("Press 1 For Push ");
		System.out.println("Press 2 for Remove ");
		System.out.println("Press 3 for TopMost Element");
		System.out.println("Press 4 for exit ");
		choice = sc.nextInt();
		
	switch(choice ) {
	
	
	case 1 : System.out.println("Enter a Number to add in Stack : ");
	int ele = sc.nextInt();
	s.push(ele);
	System.out.println(s);
	break ;
	
	
	
	case 2 : if (s.isEmpty()) {
		System.out.println("Stack is empty ! ");
	}else {
		System.out.println("Removing topmost Element from the Stack " );
		s.pop();
		System.out.println("After remove Stack"+ s);
	}
	break ;
	
	
	case 3 : if (s.isEmpty()) {
		System.out.println("Stack is Empty..!");
	}else {
		System.out.println("TopMost Element = " + s.peek());
	}
	break ;
	
	
	case 4 : System.out.println("Terminated");
	System.exit(0);
	
	
	default : System.out.println("Invalid input : ");
	
	
	}
	
	
	
	}while (true);
	 
	
	
}
}
