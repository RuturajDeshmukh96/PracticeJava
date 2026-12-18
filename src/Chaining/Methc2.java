package Chaining; // package name

public class Methc2 { // class for simple method chaining
    public  Methc2 m1 (String name ) { // method 1 taking name and returning Methc2
        System.out.println("this is first method   "+ name ); // printing name
        return this; // returning same object for chaining
    }
    public Methc2 m2 (int age ){ // method 2 taking age
        System.out.println("the age is   " + age ); // printing age
        return this; // returning current object
    }

    static void main() { // main method to run code
        Methc2 m =  new Methc2(); // creating object of Methc2
        m.m1("Rutu").m2(23); // chaining m1 and m2 calls together
        //System.out.println(m1+m2);
    }
}

/*
 * Study Note Summary:
 * A short program showing method chaining with just two methods, m1 and m2.
 * Both methods return 'this' so we can write m.m1("Rutu").m2(23) in one line.
 * This prints the name first and then the age without making extra varibles.
 */
