package Practice; // package name

public class M1 { // class M1 starts here

    public static void main(String[] args) { // main method runs first

        SachinTendulkar("Sachin Tendulkar & The Straight drive "); // calling SachinTendulkar with a string
        RohitSharma("Rohit Sharma  & Pull Shot is my favorite shot "); // calling RohitSharma method
        ViratKohali("Virat Kohali & Cover Drive is my favorite shot"); // calling ViratKohali method

    }

    // static method taking name paramter for Rohit Sharma
    public static void RohitSharma(String name) {
        System.out.println("The commentator ask to to audience1 tell me your favorite crickter & shot :- " + name); // printing message with passed text
    }
        // static method taking name paramter for Virat Kohali
        public static void ViratKohali(String name){
            System.out.println("The commentator ask to to audience2 tell me your favorite crickter & shot :- " + name); // printing message with passed text
        }
        // static method taking name paramter for Sachin Tendulkar
        public static void SachinTendulkar(String name ){
    System.out.println("The commentator ask to audienc3 tell me your favorite crickter & shot :- " + name ); // printing message with passed text

    // closing SachinTendulkar method
    }//
// closing class M1
}//
/*
 * This program practices calling multiple static methds that accept a String paramter.
 * Inside main, we call SachinTendulkar, RohitSharma, and ViratKohali with different strings.
 * Each method joins the passed name string with a sentence and prints it out.
 * Because all three methods are static, no object is needed to call them.
 */

