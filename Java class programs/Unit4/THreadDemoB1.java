
class MyThreadB extends Thread{
    MyThreadB(){
        start();//hunt for run()
    }
    public void run(){
        //working
        for(int i=0;i<5;i++){
            System.out.println("child thread:"+i);
            try {
                    Thread.sleep(500);//checked EXP
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class THreadDemoB1 {
    public static void main(String[] args) {
        new MyThreadB();
        for(int i=0;i<5;i++){
            System.out.println("Parent Thread:"+i);
            try {
                Thread.sleep(1000);//checked exception
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
