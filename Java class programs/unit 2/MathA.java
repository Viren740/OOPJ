//Math:java.lang.Math
public class MathA {
    public static void main(String[] args) {
        System.out.println("Math.PI:"+Math.PI);
        System.out.println("Math.E:"+Math.E);//Euler's no.
        //methods
        System.out.println("Math.abs:"+Math.abs(-9.8));//9.8
        System.out.println("Math.min(20,2):"+Math.min(20,2));
        System.out.println("Math.min(20,10,2):"+Math.min(20,Math.min(10,2)));
        System.out.println("Math.max(20,10,2):"+Math.max(20,Math.max(10,2)));
        System.out.println("Math.sqrt(900):"+Math.sqrt(900));
        System.out.println("Math.pow(5,3):"+Math.pow(5,3));
        System.out.println("Math.ceil(30.89):"+Math.ceil(30.89));//31
        System.out.println("Math.floor(30.89):"+Math.floor(30.89));//30
        System.out.println("Math.sin(Math.PI/2):"+Math.sin(Math.PI/2));
        System.out.println("Math.cos(Math.PI/2):"+Math.cos(Math.PI/2));
        for (int i = 0; i < 10; i++) {
            System.out.println((int)(Math.random()*100)+1);//0.0 & 1.0
        }
        
    }
}
