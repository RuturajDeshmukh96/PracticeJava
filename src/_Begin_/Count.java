package _Begin_;

public class Count extends Thread {


    @Override
    public void run(){
         int sum = 0 ;
        for (int i = 1; i<=  10 ; i++){
            sum = sum + i;
            System.out.println("Sum :" + sum);
        }
        try{
            Thread.sleep(12);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }




}
