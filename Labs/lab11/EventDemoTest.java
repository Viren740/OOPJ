interface EventListener {
    void performEvent();
}

interface MouseListener extends  EventListener {
    void mouseClicked();
    void mousePressed();
    void mouseReleased();
    void mouseMoved();
    void mouseDragged();
}

interface KeyListener extends EventListener {
    void keyPressed();
    void keyReleased();
}

class EventDemo implements MouseListener, KeyListener {
    
    
    
    public void performEvent() {
        System.out.println("Performing event action...");
    }
    
    
    public void mouseClicked() {
        System.out.println("Mouse clicked!");
    }
    
    
    public void mousePressed() {
        System.out.println("Mouse pressed!");
    }
    
    
    public void mouseReleased() {
        System.out.println("Mouse released!");
    }
    
    
    public void mouseMoved() {
        System.out.println("Mouse moved!");
    }
    
    
    public void mouseDragged() {
        System.out.println("Mouse dragged!");
    }
    
    
    public void keyPressed() {
        System.out.println("Key pressed!");
    }
    
    
    public void keyReleased() {
        System.out.println("Key released!");
    }
}

public class EventDemoTest {
    public static void main(String[] args) {
        EventDemo event = new EventDemo();
        
        System.out.println("EventListener Method");
        event.performEvent();
        
        System.out.println(" MouseListener Methods ");
        event.mouseClicked();
        event.mousePressed();
        event.mouseReleased();
        event.mouseMoved();
        event.mouseDragged();
        
        System.out.println("KeyListener Methods");
        event.keyPressed();
        event.keyReleased();
    }
}
