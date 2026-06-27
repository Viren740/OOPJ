import java.util.Scanner;

class CubeInfo{

    double height;
    double width;
    double depth;

    void setter(double h, double w, double d){
        height = h;
        width = w;
        depth = d;
    }

    double getter(){
        return height*width*depth;
    }
    
}

public class VolumeCube {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        CubeInfo c1 = new CubeInfo();
        CubeInfo c2 = new CubeInfo();

        System.out.println("Enter h,w,d for cube 1 : ");
        c1.setter(sc.nextDouble(),sc.nextDouble(), sc.nextDouble());
        System.out.println("Enter h,w,d for cube 2 : ");
        c2.setter(sc.nextDouble(),sc.nextDouble(), sc.nextDouble());

        System.out.println("volume of cube 1 : "+c1.getter());
        System.out.println("volume of cube 2 : "+c2.getter());

        sc.close();
    }
}
