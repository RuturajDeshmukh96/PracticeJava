package cyberSucess_javaTraining; // package declaration


// class showing static variable shared across objects
public class stat {
	// instance variables separate for every object
	String name = "Ruturaj";
	int age = 19  ;
	// static varible shared by all objects of this class
	static String school = "sveri";
	
	
	
	// constructor to set name and age when object is made
	stat (String name , int age ){
		this.name = name ; // assigning name
		this.age = age ; // assigning age
	}
	
	
	
	// method to print name, age, and shared school name
	public void show () {
		System.out.println(name + "----"+ age + "---------------"+school  );
	}
	
	
	
	// main method where code starts
	public static void main(String[] args) {
		stat s1 = new stat ("Ruturaj",23); // creating first object s1
		stat s2 = new stat ("rutu",21); // creating second objct s2
		
	s1.show(); // printing s1 details with sveri
	
	
	s2.show(); // printing s2 details with same sveri
	}
}

/*
 * This file explains how static variables work with multiple objects.
 * name and age are instance fields so s1 and s2 get their own copies.
 * school is static so both objects share the same value "sveri".
 * show() prints each object's info along with the common school name.
 */
