class Car {
    void drive() {
        System.out.println("Driving car");
    }
}

class Bmw extends Car implements Runnable {
    @Override
    public void run() {
        System.out.println("thread is here");
    }
}

public class Runnnable {
    public static void main(String[] args) {
        Bmw bm = new Bmw();
        Thread t = new Thread(bm);
        bm.drive();
        t.start();

    }
}
