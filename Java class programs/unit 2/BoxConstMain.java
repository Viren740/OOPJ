class Cube2A{
    double height;
    double width;
    double depth;
    public Cube2A()
    {   //setter:to set init value
        System.out.println("inside constructor");
        height=1;
        width=1;
        depth=1;
    }
    // void Cube2A(){
    //       System.out.println("outside constructor");
        
    // } IF I CANT ERROR IN LINE 38, SO U WILL EXICUTE THAT CONSTRUCRTOR 2ND TIME BEACUESE NEW KEYWORD PASS ONLY 1 TIME.
    void setter(double h,double w,double d){
        height=h;
        width=w;
        depth=d;
    }
    double calVol(){//getter
        return height*width*depth;
    }
    
}
public class BoxConstMain {
    public static void main(String[] args) {
        Cube2A c1 = new Cube2A();
        Cube2A c2=new Cube2A();
        c1.setter(10, 10, 10);
        c2.setter(20, 20, 20);
        double v=c1.calVol();
        System.out.println("C1 volume of cube="+v);

         v=c2.calVol();
        System.out.println("C2 volume of cube="+v);

        c1.Cube2A();//ERROR
        c1.setter(v, v, v);
    }
}
