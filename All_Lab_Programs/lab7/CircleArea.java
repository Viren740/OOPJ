import java.util.Scanner;

class Circle{
    double radius;
    
    Circle(double r){
        radius = r;
    }

    double Area(){
        return radius*radius*Math.PI;
    }
}
public class CircleArea{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("enter radius of circle : ");
        Circle c1 = new Circle(sc.nextDouble());

        double ar = c1.Area();

        System.out.println("area of circle is : "+ar);

        sc.close();
    }
}