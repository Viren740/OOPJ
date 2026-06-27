//super keyword:
//1)calling super class constructor
class Shape{
    String name;
    Shape(){//automatic
        System.out.println("Shape()");
    }
    Shape(String name){//constructor overloading
        this.name=name;
        System.out.println("Shape(name):"+name);
    }
}
class Circle extends Shape{
    String shape_nm="circle";
    Circle(){
        super("calling frm circle");//call param const of parent class
        System.out.println("Circle()"+shape_nm);
    }
}
public class SuperDemoB {
    public static void main(String[] args) {
        Circle c=new Circle();
    
    }
}
