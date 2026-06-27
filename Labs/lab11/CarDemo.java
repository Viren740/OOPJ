
interface Car {
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}

class Mustange implements Car {
  
    public void moveForward() {
        System.out.println("Mustange is moving forward...");
    }
    
  
    public void moveBackward() {
        System.out.println("Mustange is moving backward...");
    }
    
  
    public void moveLeft() {
        System.out.println("Mustange is turning left...");
    }
    
  
    public void moveRight() {
        System.out.println("Mustange is turning right...");
    }
    
  
    public void applyBreak() {
        System.out.println("Mustange brake applied!");
    }
}

class Thar implements Car {
  
    public void moveForward() {
        System.out.println("Thar is moving forward with power...");
    }
    
  
    public void moveBackward() {
        System.out.println("Thar is moving backward...");
    }
    
  
    public void moveLeft() {
        System.out.println("Thar is turning left...");
    }
    
  
    public void moveRight() {
        System.out.println("Thar is turning right...");
    }
    
  
    public void applyBreak() {
        System.out.println("Thar brake applied!");
    }
}

public class CarDemo {
    public static void main(String[] args) {
        System.out.println(" Mustange Car Demo ");
        Car Mustange = new Mustange();
        Mustange.moveForward();
        Mustange.moveLeft();
        Mustange.moveRight();
        Mustange.moveBackward();
        Mustange.applyBreak();
        
        System.out.println(" Thar Car Demo ");
        Car thar = new Thar();
        thar.moveForward();
        thar.moveLeft();
        thar.moveRight();
        thar.moveBackward();
        thar.applyBreak();
    }
}
