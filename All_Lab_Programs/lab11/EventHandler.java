interface EventListener{
    void performEvent();
}
interface MouseListener extends EventListener {
    void mouseClicked();
    void mousePressed();
    void mouseReleased();
    void mouseMoved();
    void mouseDragged();
}
interface KeyListener extends EventListener{
    void keyPressed();
    void keyReleased();
}
class EventDemo implements MouseListener,KeyListener{

    @Override
    public void performEvent() {
       System.out.println("Event is performed");
    }

    @Override
    public void keyPressed() {
       System.out.println("KeyListener : Key is pressed");
    }

    @Override
    public void keyReleased() {
       System.out.println("KeyListener : Key is released");
    }

    @Override
    public void mouseClicked() {
       System.out.println("MouseListener : mouse is clicked");
    }

    @Override
    public void mousePressed() {
       System.out.println("MouseListener : mouse is pressed");
    }

    @Override
    public void mouseReleased() {
       System.out.println("MouseListener : mouse is released");
    }

    @Override
    public void mouseMoved() {
       System.out.println("MouseListener : mouse is moved");
    }

    @Override
    public void mouseDragged() {
        System.out.println("MouseListener : mouse is dragged");
    }

}
public class EventHandler {
    public static void main(String[] args) {
        EventDemo e = new EventDemo();
        e.performEvent();
        e.mouseDragged();
        e.mousePressed();
        e.mouseReleased();
        e.mouseClicked();
        e.mouseMoved();
        e.keyPressed();
        e.keyReleased();
    }
}
