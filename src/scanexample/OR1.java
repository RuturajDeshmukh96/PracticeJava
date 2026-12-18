package scanexample; // package name
class OR1 { // parent class representing basic phone

    public void smartPhone() { // parent methd for unlocking phone
        System.out.println(" This is smartphone is unlock using the Pincode"); // prints parent message

    }
}
class Phone extends OR1 { // child class Phone inherits from OR1
    @Override // tells java we are overriding parent method
    public void smartPhone (){ // same method name in child class replaces parent behavior
        System.out.println("the new mobile device has feature of the face unlock "); // prints child message
    }
}
class My { // separate class holding main method
    public static void main (String []  raje){ // main method starts here

        Phone obj = new Phone(); // creating objct of child class Phone

        obj.smartPhone(); // calling overridden method from Phone class
    }
}

/*
This file practices method overriding using inheritance between two classes.
OR1 is the parent class with a smartPhone method, and Phone extends it with a new version.
When we create a Phone object in My and call smartPhone(), the child version runs.
Helpful example of how @Override works in Java OOP.
*/