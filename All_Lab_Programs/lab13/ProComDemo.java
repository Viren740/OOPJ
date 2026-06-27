class Product {
    int item;
    boolean pro = false;

    synchronized void put(int item) 
    {
        while (pro)
             {
            try
             {
                wait();
            } catch (InterruptedException e)
             {
                e.printStackTrace();
            }
        }
        this.item = item;
        System.out.println("Produced : " + item);
        notify();
        pro = true;
    }

    synchronized int get() {
        while (!pro) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Consumed : " + item);
        notify();
        pro = false;
        return item;
    }
}

class Producer extends Thread {
    Product p;

    Producer(Product p) {
        this.p = p;
        start();
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            p.put(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Consumer extends Thread {
    Product p;

    Consumer(Product p) {
        this.p = p;
        start();
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            p.get();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ProComDemo {
    public static void main(String[] args) {
        Product p = new Product();
        Producer pro = new Producer(p);
        Consumer com = new Consumer(p);
    }
}
