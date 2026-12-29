package cyberSucess_javaTraining;
import java .util.*;
import java.util.Stack ;
public class Stack3 {
public static void main (String [] args ) {
	
	Scanner sc = new Scanner (System.in);
	Stack <Integer > s = new  Stack <Integer>();
	int choice ; 
	do {
		System.out.println("=============Menu==============");
		System.out.println("Add : ");
		System.out.println("Remove : ");
		System.out.println("Check the Top : ");
		System.out.println("Exit : ");
		System.out.println("Enter Your Choice : ");
		 choice = sc.nextInt();
		
	switch(choice ) {
	case 1 : 
		System.out.println("Enter a Element push into Staack : ");
		int ele = sc.nextInt();
		s.push (ele );
		System.out.println("After Pushing Stack =  " + s );
		break ;
	
	case 2 : 
		if (s.isEmpty()) {
			System.out.println("Stack is Empty : ");
		}else {
		System.out.println("Removeing last element from stack : "  + s );
		s.pop();}
		break ;
		
		
	case 3 : 
		if (s.isEmpty()) {
			System.out.println("Stack is Empty : ");
		}else {
			System.out.println("Top most element in the stack is : " );
			System.out.println(s);
	break ;
		
	case 4 : System.out.println("Terminated");
	System.exit(1);
	
	
	default : System.out.println("Invalid Input "); 
	}
	}while (true );
}
}
	
