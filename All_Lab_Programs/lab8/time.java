
import java.util.Scanner;
class Time {
    int hours;
    int mins;
    int secs;
    Time() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter hours");
        hours = sc.nextInt();
        System.out.println("Enter minuts");
        mins = sc.nextInt();
        System.out.println("Enter second");
        secs = sc.nextInt();
    }
    Time(int hours,int mins,int secs) {
        this.hours=hours;
        this.mins=mins;
        this.secs=secs;
    }
    Time add(Time t1, Time t2) {
        Time t3 = new Time(0,0,0);
        t3.hours = t1.hours + t2.hours;
        t3.mins = t1.mins + t2.mins;
        t3.secs = t1.secs + t2.secs;
        while (t3.secs >= 60) {
            t3.mins++;
            t3.secs -= 60;
        }
        while (t3.mins >= 60) {
            t3.hours++;
            t3.mins -= 60;
        }
        return t3;
    }
}
public class time {
    public static void main(String[] args) {
        System.out.println("Enter the Time 1");
        Time t1 = new Time();
        System.out.println("Enter the Time 2");
        Time t2 = new Time();
        Time t3 = new Time(0,0,0);
        t3 = t3.add(t1, t2);
        System.out.println(t3.hours+":"+t3.mins+":"+t3.secs);
    }
  }
