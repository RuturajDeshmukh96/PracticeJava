package oops; // package declaration

public class Programmer { // parent class Programmer
    String alisname ; // alias name of programmer
    String ipaddress; // ip address string
    public Programmer(String alisname ,String ipaddress){ // parent constructor
        this.alisname=alisname; // assigning alias name
        this.ipaddress=ipaddress; // assigning ip address
    }
    public void writeCode(){ // method in parent class
        System.out.println("The codder is writting code in intellij"); // printing coder line
        System.out.println("The name of hackeer is : " + alisname + "\nip addressof the hacker is : " + ipaddress); // printing alias and ip
    }
    public void scansystem(){ // parent scan method with no parameters
        System.out.println(" scanning local devices  "); // prints scanning text

    }
}
interface SecurityTools { // interface for security actions
    void byPass(); // abstract method to bypass firewall

    default void hideIp() { // defult method with body in interface
        System.out.println("Ip address is hide now--- you are a ghost now "); // prints ip hidden message
    }
}
class EthicalHacker extends Programmer implements SecurityTools { // child class inheriting Programmer and SecurityTools
    int Bounty; // extra variable for bounty amount


    public EthicalHacker(String alisname, String ipaddress, int Bounty) { // child constructor
          super(alisname, ipaddress); // calling parent Programmer constructor
          this.Bounty=Bounty; // storing Bounty
          System.out.println("The bounty is " + Bounty); // printing bounty
    }

    public static void main(String[] args) { // main methd where program begins

        EthicalHacker obj = new EthicalHacker("Rutu_pro", "121.878.121", 800); // creating EthicalHacker object
        obj.writeCode(); // calling overridden writeCode()
        obj.hideIp(); // calling interface default hideIp()
        obj.byPass(); // calling overridden byPass()

obj.scansystem(123321); // calling overloaded scansystem with int
obj.scansystem("960361"); // calling overloaded scansystem with String

    }

    @Override // overriding writeCode from Programmer
    public void writeCode() {
        System.out.println("The codder is writting the advanced code in intellij"); // child message
        super.writeCode(); // also calling parent's writeCode()
    }

    @Override // implementing abstract byPass method from SecurityTools
    public void byPass() {
        System.out.println("The firewall is passed Succesfully "); // prints bypass message
    }

    public void scansystem(String ownip) { // overloaded scansystem taking String
        System.out.println("scanningg for own-ip found & " + ownip); // prints own ip

    }

    public void scansystem(int targetip) { // overloaded scansystem taking int
        System.out.println("scanning for the  target-ip found % " + targetip); // prints target ip
    }
}

/*
 * Summary: This file practices inheritance, interfaces, super(), overriding and method overloading.
 * Programmer is the parent class and SecurityTools is an interface with abstract and default methods.
 * EthicalHacker extends Programmer, implements SecurityTools, and adds overloaded scansystem() methods.
 * In main, an EthicalHacker object runs overridden, inherited, interface and overloaded methods together.
 */

