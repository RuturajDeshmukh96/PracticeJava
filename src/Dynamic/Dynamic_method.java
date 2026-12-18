package Dynamic; // package for runtime polymorphism and dynamic method dispatch



class Phone { // parent class Phone
    // method available in Phone
    public void phone (){
        System.out.println("Good Morning... This is the phone  "); // prints greeting from Phone
    }
    // on method in parent class that can be overiden by child
    public  void on () {
        System.out.println("Turning on Phonne "); // prints turning on phone message
    }
}

class Smartphone extends Phone { // child class Smartphone inheriting from Phone

    // extra method only present in Smartphone
    public void smartPhone () {
        System.out.println("This is SmartPhone"); // prints smartphone message
    }
    // overriding parent's on() method in child class
    public  void on () {
        System.out.println("Turning on SmartPhonne "); // prints turning on smartphone message
    }
}

public class Dynamic_method { // main class to run this programe
    public  static void main (String [] args ){ // main method starts here
        Phone p1 = new Smartphone(); // upcasting: Phone reference pointing to Smartphone object
        p1.on(); // calls Smartphone's on() at runtime (dynamic method dispatch)
        ((Smartphone) p1).smartPhone(); // downcasting p1 to Smartphone so we can call smartPhone()
        p1.phone(); // calling inherited phone() method from Phone
        Phone p2 = new  Phone (); // normal Phone object with Phone reference
        p2.on(); // calls Phone's own on() method

    }
}

/*
 * Summary: This program shows dynamic method dispatch and type casting with Phone and Smartphone.
 * A Phone reference p1 holds a Smartphone object, so p1.on() runs Smartphone's overridden method.
 * To call smartPhone() which only exists in the child class, p1 is cast down to Smartphone.
 * Another object p2 of type Phone calls the original parent on() method.
 */
