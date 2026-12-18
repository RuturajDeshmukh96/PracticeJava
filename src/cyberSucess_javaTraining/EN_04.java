package cyberSucess_javaTraining; // package name
// parent class for car details
class EN_05{
	
// private varibles to hide car name and speed
private String carName ;
private String carSpeed;

// setter method to set car name and speed
public void setValues(String carName, String carSpeed) {
	this.carName =carName; // assigning car name
	this.carSpeed = carSpeed ; // assigning car speed
	
}

// method returning car name (used like a getter)
public String setname() {
	return this.carName;
}

// method returning car speed (used like a getter)
public String setspeed() {
	return this.carSpeed;
}
// normal method in parent class
public void run() {
	System.out.println("This method is from base class"); // printing base class message
}
}


// child class extending EN_05 parent class
public class EN_04 extends EN_05 {
// main method to run the code
public static void main (String [] args) {
	EN_05 R = new EN_05(); // creating object of EN_05
	
R.run(); // calling run method from parent
R.setValues("Supraaaaa","220 hr/km"); // passing car name and speed
System.out.println("This Is Printing The Name of the Car : "+R.setname()); // printing car name
System.out.println("This Is  Printing Top Speed of the Car : " + R.setspeed()); // printing top speed
}
}

/*
 * This code mixes inheritance and encapsulation consept using car data.
 * EN_05 holds private carName and carSpeed with methods to set and read them.
 * EN_04 extends EN_05 and runs main method to test it.
 * Inside main we make an object, call run(), set car info, and print it.
 */
