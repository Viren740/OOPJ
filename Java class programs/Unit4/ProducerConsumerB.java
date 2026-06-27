//wait() : apply lock
//notify(): release lock
class ProductB{
    int item;
    boolean isProducing=false;
    synchronized void put(int item){
        while(isProducing){//if product is produced
            try {
                wait();//LOCK wait till notify: checked exp
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.item=item;
        System.out.println("Produced: "+item);
        notify(); // release lock
        isProducing=true;
    }
    synchronized int get(){
        while(!isProducing){
            try {
                wait();//LOCK
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        System.out.println("consumed:"+item);
        notify();//release Lock
        isProducing=false;
        return item;
    }
}
class ProducerB extends Thread{
    ProductB p;
    ProducerB(ProductB p){
        this.p=p;
        start();
    }
    public void run(){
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
class ConsumerB extends Thread{
    ProductB p;
    ConsumerB(ProductB p){
        this.p=p;
        start();
    }
    public void run(){
        for(int i=1;i<=5;i++){
            p.get();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class ProducerConsumerB {
    public static void main(String[] args) {
        ProductB p=new ProductB();
        ProducerB pr=new ProducerB(p);
        ConsumerB cr=new ConsumerB(p);
    }
}
