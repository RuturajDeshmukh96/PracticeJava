package inheritance; // package folder name

public class Multy { // empty public class matching file name
}
interface One { // first interface
    void main1 () ; // abstract method main1()
}
interface Two { // second interface
    void main1 () ; // same abstract method name main1()
}
class Three implements One , Two { // Three implements both One and Two interfaces
    @Override // providing one shared body for main1()
    public void main1 (){ // method body of main1()
        System. out .println("this is printing the multiple Inheritance"); // prints message
    }
public static void main(String [] args ){ // main method starts execution
        Three o = new Three (); // creating Three objct
        o.main1  (); // calling overridden main1() method
}
}

/*
 * Study Note Summary:
 * A simple example of multiple inheritance consept using two interfaces One and Two.
 * Both interfaces declare main1(), and class Three implements both of them.
 * Three writes one body for main1() and calls it from the main method.
 */