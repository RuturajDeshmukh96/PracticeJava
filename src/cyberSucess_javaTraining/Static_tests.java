package cyberSucess_javaTraining; // package name

// outer class Static_tests
public class Static_tests {
	
      // nested static class inside Static_tests
      static class rutu {
    	  // private methd inside nested class
    	  private void sysom() {
    		  System.out.println("This is from the nested static class : "); // prints message
    		  
    	  }
      }
      // main method starts execution
      public static void main(String[] args) {
    	  // creating objct of nested static class using Outer.Inner
    	  Static_tests . rutu obj = new Static_tests.rutu ();
    	  
    	 obj.sysom(); // calling private method from outer class main
	}
      }

// static = we can create static class only inside a class means nested class 
// for creating object of that class we need to create first main class then nested class using . 
// for example Main.static_class c1 = new Main.static_class ();

/*
 * This programe shows how a static nested class works in java.
 * rutu is a static class written inside the outer Static_tests class.
 * In main we make its object using Static_tests.rutu without an outer object.
 * Even though sysom() is private, main inside the outer class can call it.
 */