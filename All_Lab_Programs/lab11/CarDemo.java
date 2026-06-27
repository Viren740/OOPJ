import java.util.Scanner;

interface Car{
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}
class Swift implements Car{

    @Override
    public void moveForward() {
        System.out.println("Swift : moves forward");
    }

    @Override
    public void moveBackward() {
        System.out.println("Swift : moves backward");
    }

    @Override
    public void moveLeft() {
        System.out.println("Swift : moves left");
    }

    @Override
    public void moveRight() {
        System.out.println("Swift : moves right");
    }

    @Override
    public void applyBreak() {
       System.out.println("Swift : applies break");
    }

}
class Thar implements Car{

    @Override
    public void moveForward() {
        System.out.println("Thar : moves forward");
    }

    @Override
    public void moveBackward() {
       System.out.println("Thar : moves backward");
    }

    @Override
    public void moveLeft() {
       System.out.println("Thar : moves left");
    }

    @Override
    public void moveRight() {
       System.out.println("Thar : moves right");
    }

    @Override
    public void applyBreak() {
       System.out.println("Thar : applies break");
    }

}
public class CarDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the car name (swift/thar): ");
        String name = sc.next();

        Car c;

        if(name.equalsIgnoreCase("thar")){
            c = new Thar();
        }
        else if(name.equalsIgnoreCase("swift")){
            c = new Swift();
        }
        else{
            System.out.println("Invalid name");
            sc.close();
            return;
        }
        c.moveForward();
        c.moveBackward();
        c.moveLeft();
        c.moveRight();
        c.applyBreak();

        sc.close();
    }
}
