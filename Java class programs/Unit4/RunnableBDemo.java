//Implementing Thread using Runnable Interface
class RunThB implements Runnable{
    Thread t;
    RunThB()
    {
        t=new Thread(this);
        t.start();//run()
    }
    public void run(){
        for (int i = 0; i < 5; i++)
             {
            System.out.println("Child Thread:"+i);
            try 
            {
                Thread.sleep(500);
            } catch (InterruptedException e) 
            {
                e.printStackTrace();
                System.out.println("in catch:"+e.toString());
            }
        }
        System.out.println("Child Thread ends!");
    }

}
public class RunnableBDemo {
    public static void main(String[] args) 
                      throws InterruptedException {
        new RunThB();
        for (int i = 0; i < 5; i++) {
            System.out.println("Parent Thread:"+i);
            Thread.sleep(500);
        }
        System.out.println("parent thread ends!");
    }
}
