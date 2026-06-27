abstract class VehicleB1{
    String vType;
    void getter(){//concrete method
        System.out.println("inside getter meth");
    }
    //abstract methods
    abstract void setType(String vType);
    abstract double getAvg();
}
abstract class FerrariB extends VehicleB1{
    
    void setType(String vType) {
        System.out.println("vType:"+vType);
    }
    // double getAvg() {
    //     return 8.5;
    //  }
}
public class AbstractDemo2 {
    public static void main(String[] args) {
        VehicleB1 v=new FerrariB();//DMD
        v.setType("Car");
        System.out.println("avg:"+v.getAvg());
    }
}
