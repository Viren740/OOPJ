class GoodMorning implements Runnable{
    Thread t;

    GoodMorning(){
        t = new Thread(this);
        t.start();
    }
    public void run(){
        while (true)
            {
            System.out.println("Good Morning");
            try 
            {
                Thread.sleep(1000);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
class GoodAfternoon implements Runnable{
    Thread t;

    GoodAfternoon()
    {
        t = new Thread(this);
        t.start();
    }
    public void run()
    {
        while (true)
            {
            System.out.println("After Morning");
            try 
            {
                Thread.sleep(3000);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
public class GreetingsDemo {
    public static void main(String[] args) {
        new GoodMorning();
        new GoodAfternoon();
    }
}
