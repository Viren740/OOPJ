import java.util.Random;
import static java.lang.Math.*;

class NumGenerator extends Thread{
    public void run(){
        Random r = new Random();

        while (true) {
            int n = r.nextInt(100);
            System.out.println("Number generated is : "+n);

            if(n%2 == 0){
                new SqThrd(n);
            }
            else{
                new CbThrd(n);
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class SqThrd extends Thread{
    int n;

    SqThrd(int n){
        this.n = n;
        start();
    }
    public void run(){
        System.out.println("Square of number is : "+pow(n,2));
    }
}
class CbThrd extends Thread{
    int n;

    CbThrd(int n){
        this.n = n;
        start();
    }
    public void run(){
        System.out.println("Cube of odd number : "+ pow(n,3));
    }
}
public class NumberDemo {
    public static void main(String[] args) {
        NumGenerator n = new NumGenerator();
        n.start();
    }
}
