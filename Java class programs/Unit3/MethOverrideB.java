//Method overriding: meth with same name & signature
//implement overriding with inheritance
class ShapeB1{
    void drawB(){
        System.out.println("draw shape");
    }
}
class Rectangle extends ShapeB1{
    void drawB(){//overriden method
        super.drawB();
        System.out.println("draw Rectangle");
    }
}
class Sphere extends ShapeB1{
    void drawB(){//overriden method
        System.out.println("draw Sphere");
    }
}
public class MethOverrideB {
    public static void main(String[] args) {
        //ShapeB1 s=new ShapeB1();
        Rectangle r=new Rectangle();
        Sphere sp=new Sphere();
        //s.drawB();
        r.drawB();
        sp.drawB();

    }
}
