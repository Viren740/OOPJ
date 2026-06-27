import java.util.Scanner;

class Angle{
    double hour;
    double minute;

    Angle(double h, double m){
        hour = h;
        minute = m;
    }

    void AngleMeasure(){
        double hrs = (30 * hour) + (0.5 * minute);
        double mins = (6 * minute);

        double diff = Math.abs(mins - hrs);

        double angle = Math.min(diff , 360-diff);

        System.out.println("Smallest angle between hour and minute hand is : "+angle);
    }
}
public class AngleMeasuring {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hours and Minutes : ");
        Angle a1 = new Angle(sc.nextDouble(), sc.nextDouble());
        a1.AngleMeasure();

        sc.close();
    }
}
