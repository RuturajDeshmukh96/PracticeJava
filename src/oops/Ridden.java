package oops;

public class Ridden {
    public void run (){
        System.out.println("This is from Parent : ");
    }
}
class Ride extends Ridden {
 //@Override
        public void run (){
            System.out.println("OverRidden method : ");
        }

public static void main (String [] args ){
    Ridden r = new Ride ();
    r.run();

}
}