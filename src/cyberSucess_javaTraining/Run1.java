package cyberSucess_javaTraining; // package name

// parent class Run1
public class Run1 {
	
	//package cyberSucess_javaTraining;

	//public class Run {
	// instance varibles for name and age
	String name ;
	int age ;
	// constructor to set name and age
	Run1 (String name , int age ){
		this .age = age ; // storing age
		this.name = name ; // storing name
	}
	// method to print name and age
	public void show () {
		System.out.println("Name :" + name + "Age :" + age  );
	} 
	}
	// child class Root5 inheriting from Run1
	class Root5 extends Run1 {
		float marks ; // child class field for marks
		// construtor passing name and age to parent using super
		Root5 (String name , int age ,float marks  ){
			super (name ,  age ); // calls Run1 constructor
			this. marks = marks ;  // sets marks for Root5
		}
		// main method inside child class
		public static void main (String [] args  ) {
			
			Root5 r1 = new Root5 ("Ruturaj", 17,89.0f); // creating Root5 object
			r1.show(); // calling parent show() method
			
		}
	}

/*
 * This programe is another practice of inheritance with super keyword.
 * Run1 is the parent class holding name, age, and show() method.
 * Root5 extends Run1 and passes name and age up using super().
 * Main method in Root5 creates an object and prints name and age.
 */


