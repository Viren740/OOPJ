//t1: print Odd
//t2: print even
//t3: print time
import java.time.LocalTime;
class THB1 extends Thread{
    int n1,n2;
    THB1(int n1,int n2){
        this.n1=n1;
        this.n2=n2;
        start();
    }
    public void run(){
        for (int i = n1; i <= n2; i++) {
            if(i%2!=0){
                System.out.println("Odd Thread:"+i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
class THB2 extends Thread{
    int n1,n2;
    THB2(int n1,int n2){
        this.n1=n1;
        this.n2=n2;
        start();
    }
    public void run(){
        for (int i = n1; i <= n2; i++) {
            if(i%2==0){
                System.out.println("Even Thread:"+i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
class Th3Time implements Runnable{
    Thread t;
    Th3Time(){
        t=new Thread(this);
        t.start();
    }
    public void run(){
        for (int i = 0; i < 5; i++) {
            System.out.println("Time="+LocalTime.now());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }        }    }} 
public class ThreeThreadDemoB {
    public static void main(String[] args) {
        THB1 t1=new THB1(10, 30);
        THB2 t2=new THB2(10, 30);
        Th3Time t3=new Th3Time();
    }
}
