package Practice; // package declaration

public class Final1 { // class Final1 starts here

    // final static methd cannot be overiden by any subclass
    final static  void Done (){
        System.out.println("This is the final method "); // prints message
    }
    public static  void  main (String [] args ){ // main method runs first
        Done(); // calling static method Done directly
    }
}
/*
 * This short file shows how a final static methd works in Java.
 * Marking a method final means child classes cannot override it later.
 * Because it is also static, we can call Done() directly inside main without making an object.
 * When executed, it simply prints the message once.
 */
