package cyberSucess_javaTraining; // package name where this java file is saved

// main parent class for crop details
public class Crop {
// varibles to store farmer and crop info
String farmerName ;
String cropName ;
int  weight;
int price  ;


// construtor to set all crop values when objct is created
public Crop(String farmerName, String cropName, int weight, int price    ){
	// this keyword points to current class varibles
	this.farmerName= farmerName ; 
	this.cropName = cropName;
	this.weight = weight ;
	this.price = price ;
}

// method to show market price message
public void calMarketprice() {
	System.out.println(" Calculated Market Prices of crop is : "); // prints heading text
}


// main method where programe starts running
public static void main (String [] name) {
	// making Tomato object and passing values
	Tomato T = new Tomato("Ruturaj : ", "tomato : ",500,50);
	T.detailsT(); // calling method to print tomato details
	T.calMarketprice(); // calling overridden price method
	
	// making Wheat object and passing values
	Wheat T1 = new Wheat ("Soham : ","Wheat : ",100,90);
	T1.detailsW(); // calling method to print wheat details
	T1.calMarketprice(); // calling overridden price method
	 
	
}

}
// child class Tomato inheriting from Crop
class Tomato extends Crop {
	// constructor calling parent class constructor using super
	public Tomato(String farmerName, String cropName,int   weight , int price ){
	super(farmerName, cropName,weight,price );
	//this.price = price ;
	}
	// prints all details of tomato crop
	public void detailsT ( ) {
		System.out.println("Crop detailes : Farmer name = "+farmerName +"Crop name =   "+ cropName+"  Weight =  "+ weight+"  Market price =  " + price );
	}
	// overriding parent method for tomato price calculation
	@Override
		public void calMarketprice() {
		System.out.println("Let's calculate the price of the tomato based on its weight : ");
		price = price * weight ;  // multiplying price and weight to get total
		System.out.println(price ); // printing final price
	}
}

// child class Wheat inheriting from Crop
class Wheat extends Crop {
	
	// constructor sending values to parent Crop constructor
	public Wheat (String farmerName, String cropName,int   weight , int price ){
		super(farmerName, cropName,weight,price );
	}
	// prints all details of wheat crop
	public void detailsW ( ) {
		System.out.println("Crop detailes : Farmer name = "+farmerName +"Crop name =  "+ cropName+"  Weight = "+ weight+"   Market price = " + price);
	}
	// overriding parent method to calculate wheat price
	@Override 
	public void calMarketprice () {
		System.out.println("Let's calculate the price of the Wheat based on its weight : ");
		price = price * weight ; // multiplying rate with weight
		System.out.println(price); // printing final wheat price
		
	}
	
	}

/*
 * This programe covers inheritance and method overriding in java.
 * Crop is the parent class and Tomato and Wheat are child classes.
 * Both child classes use super() to pass data to parent construtor.
 * Each child class calculates total crop price by multiplying price and weight.
 */
