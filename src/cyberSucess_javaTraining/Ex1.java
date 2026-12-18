package cyberSucess_javaTraining; // package name

// class showing static vs non-static access
public class Ex1 {
	static String one = "Ruturaj"; // static variable shared by whole class
	int num = 21 ; // instance varible belongs to object
	
   // normal non-static method can directly use both num and one
   void m1 () {
	   System.out.println(num+one); // joins num and string one then prints
   }
   
   
   // static method needs an object to use non-static variable num
   static void m2 () {
	   Ex1 c1 = new Ex1 (); // creating object inside static method
	   
	   System.out.println(c1.num+one); // using c1.num with static string one
   }
   // main method starts execution
   public static void main(String[] args) {
	Ex1 c = new Ex1 (); // making object of Ex1
	Ex1.m2(); // calling static methd directly with class name
	c.m1(); // calling instance method using object c
}
}

/*
 * This program explains static and non-static variables and methods.
 * Static members belong to the class and can be called with class name.
 * Non-static members need an object to access them inside static methods.
 * Both m2() and m1() print the number joined with the name Ruturaj.
 */
