interface Car_B{
    int a=99;
    void start();
    void stop();
    void turnLeft();
    void turnRight();
}
class TeslaB implements Car_B{
    public void start(){
        System.out.println("Tesla starts..."+a);
    }
    public void stop(){
        System.out.println("Tesla stops.");
    }
    public void turnLeft(){
        System.out.println("Tesla will turn left");
    }
    public void turnRight(){
        System.out.println("Tesla will turn right");
    }}
public class IntfCarDemo {
    public static void main(String[] args) {
        TeslaB t=new TeslaB();
        //Car_B t1=new TeslaB();//DMD
        t.start();
        t.turnLeft();
        t.turnRight();
        t.stop();
    }
}
