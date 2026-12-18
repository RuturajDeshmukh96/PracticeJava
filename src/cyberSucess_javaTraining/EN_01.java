 package cyberSucess_javaTraining; // package name for training files

// class showing encapsulation consept
public class EN_01 {
 // private varibles cant be accessed directly from outside
 private int a ;
 private String b ;
 
 // setter method to give values to private variables
 public void  seta (int a , String b ) {
	 this.a = a ; // storing passed int in class variable a
	 this .b = b ; // storing passed string in class variable b

 }
 // getter method to read value of a
 public int geta() {
	return this.a ; // sending back value of a
 }
 // getter method to read value of b
 public String getb() {
	 return this .b ; // sending back value of b
 }
 // main method where execution starts
 public static void main(String[] args) {
	// creating object of EN_01 class
	EN_01 r = new EN_01();
       r.seta(10 , "Run"); // calling setter to set values
  System.out.println(r.geta()); // printing a using getter
  System.out.println(r.getb()); // printing b using getter
  
}
}

/*
 * This file is about encapsulation using private variables in java.
 * We keep a and b private so they stay hidden from direct access.
 * Setter methd puts values inside them and getter methods retun those values.
 * In main we make an object and print both values after setting them.
 */
