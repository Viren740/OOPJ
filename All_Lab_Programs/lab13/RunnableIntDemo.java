class TH2 implements Runnable {
    Thread t;

    TH2() {
        t = new Thread(this);
        t.start();
    }

    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("child thread : " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("child interrupted");
        }
    }
}

public class RunnableIntDemo {
    public static void main(String[] args) {
        new TH2();

        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("main thread : " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("child interrupted");
        }
    }
}
