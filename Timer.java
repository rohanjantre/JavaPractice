class ThreadO extends Thread {

    @Override
    public void run() {
        try {
            for (int i = 0; i <= 5; i++) {
                System.out.println("Child Thread : " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Timer {

    public static void main(String[] args) throws InterruptedException {

        ThreadO n = new ThreadO();

        n.start(); // Start child thread

        n.join(); // Main thread waits here

        for (int i = 0; i <= 5; i++) {
            System.out.println("Main Thread : " + i);
        }
    }
}