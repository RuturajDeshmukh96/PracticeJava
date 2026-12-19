package Practice;

import java.sql.SQLOutput;

public class DAY1 {
    int parent = 15 ;
    int parent1 = 10 ;

    public void run (){
        int a = 10 ;
        int b = 20 ;
        System.out.println(a+b);
    }

    DAY1  (int parent , int parent1){
        this.parent= parent;
        this.parent1=parent1;
    }
}
class DAY2 extends DAY1 {
   DAY2 (int parent, int parent1) {

       super(  parent,  parent1 );
   }

    public void run1 () {
        System.out.println("Parent = "+ parent);
        System.out.println("Parent = "+ parent1);
        System.out.println(parent+parent1);

    }

    public static void main (String [] args){

    DAY2 obj =  new DAY2(500,200);
    obj.run1();
    obj.run();


    }
}
