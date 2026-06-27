import java.util.Scanner;

abstract class Vehicle{
    public abstract void startEngine();
    public abstract void stopEngine();
}
class Car extends Vehicle{

    @Override
    public void startEngine() {
        System.out.println("Car engine starts");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stops");
    }

}
class Motorcycle extends Vehicle{

    @Override
    public void startEngine() {
       System.out.println("Motorcycle engine starts");
    }

    @Override
    public void stopEngine() {
       System.out.println("Motorcycle engine starts");
    }

}
public class VehicleDemo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (car/motorcycle): ");
        String type = sc.nextLine().toLowerCase();

        Vehicle v;

        if(type.equals("car")){
            v = new Car();
        }
        else if(type.equals("motorcycle")){
            v = new Motorcycle();
        }
        else{
            System.out.println("invalid type");
            sc.close();
            return;
        }

        v.startEngine();
        v.stopEngine();

        sc.close();
    }
}
