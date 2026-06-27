//Synchronization with Thread
//1)by synchronized method-done
//2)by synchronized block
//multiplication table
class MTableB{
     void printMTable(int n){//critical region
        for (int i = 1; i <=5; i++) {
            System.out.print(n*i+" ");
            try {
                Thread.sleep(500);//checked exception
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class TabTh1 extends Thread{
    MTableB mt;
    TabTh1(MTableB mt){
        this.mt=mt;
        //start();//run()
    }
    public void run(){
        synchronized(mt){
            mt.printMTable(5);
        }
    }
}
class TabTh2 extends Thread{
    MTableB mt;
    TabTh2(MTableB mt){
        this.mt=mt;
        //start();
    }
    public void run(){
        synchronized(mt){
            mt.printMTable(100);
        }
    }
}
public class ThreadSyncB1 {
    public static void main(String[] args) {
        MTableB mt=new MTableB();
        TabTh1 th1=new TabTh1(mt);
        TabTh2 th2=new TabTh2(mt);
        th1.start();
        th2.start();
        th1.setPriority(1);
        th2.setPriority(1);
        System.out.println("th1 priority:"+th1.getPriority());
        System.out.println("th2 priority:"+th2.getPriority());
    }
}
