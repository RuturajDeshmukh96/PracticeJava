package Scenario_Based; // package declaration

 class Message { // parent class Message

    public void SMSapp(){ // parent method to send message
        System.out.println("The meessage is send using SMS message "); // prints SMS message
    }
}
class Mes extends Message { // child class Mes inheriting Message class
    @Override // tells compiler we are overriding parent method

    public void SMSapp() { // child version of SMSapp method
        System.out.println("The message is send using Whatsapp"); // prints Whatsapp message instead


    }
}

class Main { // main class to run the code
    public static void main(String[] Raje) { // main method starts here

        Message obj = new Mes(); // parent reference holding child object (runtime polymorphism)

        obj.SMSapp(); // calls the overridden method from Mes class
    }
}

/*
 * Summary: This program explains method overriding and inheritance in Java.
 * Mes extends Message and gives its own version of the SMSapp methd.
 * Even though obj has parent type Message, it holds a Mes objct,
 * so at runtime the WhatsApp message gets printed.
 */