package mcaLastSem; // package for MCA last semester practice

public class Visitors { // Visitors class to track visitor name and count

static String visitorName ; // static varible holding visitor name
static int totalVisitor = 0 ; // static counter starting at 0

// constructr taking visitorName and totalVisitor values
Visitors (String visitorName , int totalVisitor ){

	this .totalVisitor = totalVisitor  ; // assigning parameter to static totalVisitor
	this.visitorName = visitorName ; // assigning parameter to static visitorName
}
// static method to print visitor count and name
public static void show () {

	System.out.println( "Visitor count :  " + totalVisitor + " | | Visitor name : "+visitorName); // printing visitor info
}

public static void main(String[] args) { // main method starts program
	Visitors v = new Visitors  ("Ruturaj : " , 1 ); // creating Visitors object with name and count 1
   Visitors.show(); // calling static show() method using class name
}
}

/*
 * Summary: This program uses static variables and a static method to store and display visitor info.
 * The Visitors class has static fields visitorName and totalVisitor set inside the constructor.
 * In main, a Visitors object v is created with "Ruturaj : " and count 1.
 * Then Visitors.show() prints the total visitor count and visitor name to the console.
 */
