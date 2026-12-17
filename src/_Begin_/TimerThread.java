package _Begin_;

public class TimerThread  extends Thread {

    @Override
    public void run (){
        for (int i = 1 ; i <= 1000 ;  i ++ ) {
            System.out.println("Timer : " + i);
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
