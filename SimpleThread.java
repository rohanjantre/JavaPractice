class ThreadSimple extends Thread  {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread:" + i);
        }
    }

}

public class SimpleThread {
    // public static void main(String[] args) {
    // System.out.println(Thread.currentThread());
    // }

    public static void main(String[] args) {

        ThreadSimple th = new ThreadSimple();
        th.start();
        for (int i = 0; i < 5; i++) {
            System.out.println("main:" + i);
        }

    }
}
