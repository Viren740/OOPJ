
import java.util.Scanner;
 class Area {
    static  double PI = 3.14159;
    static double area(double r) {
        return PI * r * r;
    }
}
public class Area_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the r of the circle: ");
        double r = sc.nextDouble();
        double area = Area.area(r);
        System.out.println("Area of the Circle is: " + area);
        sc.close();
    }
}
