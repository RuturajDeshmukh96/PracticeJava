package oops;

import org.w3c.dom.ls.LSOutput;

public class Ridden {
    int n = 15;

    public void run() {
        System.out.println("This is from Parent : ");
    }

    public void run(int n) {
        System.out.println(n);
    }
}

    class Ride extends Ridden {
        @Override
        public void run() {
            System.out.println("OverRidden method : ");
        }

        public static void main(String[] args) {
            Ridden r = new Ride();
            r.run();
            r.run(100);

        }
    }
