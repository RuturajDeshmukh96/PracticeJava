package cyberSucess_javaTraining; // package declaration

// class to learn instance and local varibles
public class Variable {
	
	int x; // uninitialized instance variable gets defult value 0
	
	int a = 10 ; // instance variable called anywhere like in instance method but not in the static method 
	// for calling the instance variable int the static method we need to create an object o that class 
	// like as shown in static one method 
	// for assigning the value to the instance variable we need to create an object always 
	// java gives deafult 0 value to the instance variable if we not written or assign 
	
	
	// static method needs an object to read instance variable a
	public static  void one () {
		Variable v1 = new Variable (); // creating object v1
		
		int b = 20 ; // local variable inside method one
		System.out.println(v1.a+b); // adding v1.a (10) and b (20)
	}
	
	
	
	// non-static method can use instance variables directly
	public  void two () {
		int c = 30 ; // local variable inside method two
		System.out.println(a+c ); // prints 10 + 30
		System.out.println(x); // prints default value 0 of x
	}
	
	
	
// main method starts the program
public static void main (String [] args ) {
	Variable v = new Variable (); // making object v
	
	
	v.two(); // calling non-static methd using object v
	Variable .one(); // calling static method using class name
}

}

/*
 * This file shows how instance, local, and static methods work with variables.
 * Instance variable x has no value assigned so java gives it 0 by default.
 * Non-static method two() uses a and x directly, while one() needs an object.
 * Main creates an object to call two() and calls one() using the class name.
 */
