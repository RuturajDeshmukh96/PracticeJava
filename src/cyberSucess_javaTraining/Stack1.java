package cyberSucess_javaTraining;
import java.util.Scanner ;
import java.util.Stack ;
public class Stack1 {
 public static void main (String [] args ) {
	 Scanner sc = new Scanner(System.in);
	 Stack<Integer> s = new Stack<>();
	 
	 int choice ;
	 
	 do {
		 System.out.println("\n--- STACK MENU ---");
         System.out.println("1. Push");
         System.out.println("2. Pop");
         System.out.println("3. Peek");
         System.out.println("4. Exit");
         System.out.print("Enter your choice: ");
         choice = sc.nextInt();
         
         switch (choice ) {
         case 1 :   System.out.println("1. Pushing Element in Stack : ");
            s.push(choice );
            System.out.println("After Adding Element in the stack   : -   " + s);
            break ;
         
            
         case 2 : 
        	 if (s.isEmpty ()) {
        	 System.out.println("popping the element into the Stack : ");
        	 } else {
        		 s.pop();
        	 }
        	 System.out.println(s);
        	 break ; 
	 
        	 
         case 3 : 
        	 if (s.isEmpty()){
        		 System.out.println("Stack is Empty : ");
        	 }else {
        		 System.out.println("Stack top is : "+ s.peek());
        	 }
        	 System.out.println(s);
	     break ;
	 
         case 4 : System.out.println("Program is terminated : ");
         System.exit(1);
         
         default : 
        	 System.out.println("Invalid input :");
         }
 } while (true );
	
 }
}
