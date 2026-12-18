package cyberSucess_javaTraining; // package name

// class to store student info and check grade
public class Ex2 {
	// instance variables for student details
	String studName ;
	int rollNo ;
	float marks ;
	
 // method to print student details on screen
 public void displayStud () {
	 System.out.println(" || Studname :   " + studName + "  ||   Roll No : " + rollNo + " || Marks : " + marks  );
 }
 // method to check grade using if-else condtion
 void calculate () {
	if (marks <= 90 ) { // checks if marks is 90 or less
		System.out.println(" Grade A "); // prints Grade A
	} else if (marks <=  75  ) { // checks if marks is 75 or less
	System.out.println(" Grade B");
 } else if (marks <= 60 ) { // checks if marks is 60 or less
  System.out.println(" Grade C ");
}else { // runs when none of the above conditions match
	System.out.println(" Fail ");
}
}
  // main method where code starts running
  public static void main (String [] args ) {
	  Ex2 e = new Ex2 (); // creating Ex2 object
	  e.marks= 91f ; // setting marks to 91
	  e.rollNo= 15 ; // setting roll number
	  e.studName="Ruturaj"; // setting student name
	  e.displayStud(); // calling method to print info
	  e.calculate (); // calling method to print grade
}
}

/*
 * This programe stores student name, roll number, and marks in an object.
 * displayStud() prints all student details in one formatted line.
 * calculate() uses if-else statment to check the marks and print a grade.
 * In main we fill data for one student and call both methods.
 */
