class MyPoint {
    
    protected double x;
    protected double y;

    
    MyPoint() {
        x = 0;
        y = 0;
    }

   
    MyPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

   
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    
    public double distance(MyPoint p) {
        return Math.sqrt(Math.pow(p.x - x, 2) + Math.pow(p.y - y, 2));
    }


    public double distance(double x, double y) {
        return Math.sqrt(Math.pow(x - this.x, 2) + Math.pow(y - this.y, 2));
    }
}

class ThreeDPoint extends MyPoint {

   
    private double z;

   
    ThreeDPoint() {
        super(0, 0);
        z = 0;
    }

   
    ThreeDPoint(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

  
    public double getZ() {
        return z;
    }

    
    public double distance(ThreeDPoint p) {
        return Math.sqrt(
                Math.pow(p.x - x, 2) +
                Math.pow(p.y - y, 2) +
                Math.pow(p.z - z, 2)
        );
    }
}


public class CoordinatesOfPoints {
    public static void main(String[] args) {

        ThreeDPoint p1 = new ThreeDPoint(0, 0, 0);
        ThreeDPoint p2 = new ThreeDPoint(10, 30, 25.5);

        double dist = p1.distance(p2);

        System.out.println("Point 1: (0,0,0)");
        System.out.println("Point 2: (10,30,25.5)");
        System.out.println("Distance between points = " + dist);
    }
}