//Constructor with Inheritance
class VehicleB{
    int num_plate=1111;
    String fuelType;
    VehicleB(){
        System.out.println("Vehicle()");
    }
}
class CarB extends VehicleB{
    int total_seat;
    CarB(){
        System.out.println("Car()");
    }
}
public class InheritConst {
    public static void main(String[] args) {
       // VehicleB v=new VehicleB();
       CarB c=new CarB();
       //it will call const of parent class then child class
    }
}
