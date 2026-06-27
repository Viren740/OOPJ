import java.util.Scanner;
public class MeterToFeet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter measurement in Meter : ");
        double m = sc.nextDouble();
        
        System.out.print("Measurement is inches : "+(m*3.28));

        sc.close();
    }
}
