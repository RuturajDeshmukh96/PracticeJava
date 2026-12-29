package cyberSucess_javaTraining;
import java.util.*;
public class Stack {

	ArrayList<Integer> items = new ArrayList<>();
	public void push (int element ) {
		items.add(element);
	}
	
	public Integer pop() {
		if (isEmpty()) {
			System.out.println("Stack is Empty : ");
			return null ;
		}
		return items . remove (items.size() -1);
	}
public  Integer peek () {
	if (isEmpty()) {
		System.out.println("Stack is Empty NO top ele : ");
		return null ;
	}
	return items .get(items.size()-1);
}
public boolean isEmpty () {
	return items.isEmpty();
}
public static void main (String [] args ) {
	Stack s = new Stack ();
	s.push(10);
	s.push(20);
	s.push(30);
	s.push(40);
	s.push(50);
	
	System.out.println("Top element  : " + s.peek());
	System.out.println("Removed Element  : "+ s.pop());
	System.out.println("Top after pop : " + s.peek());
	
	s.pop();
	s.pop();
	s.pop();
}
}
