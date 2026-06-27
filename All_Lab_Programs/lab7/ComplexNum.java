import java.util.Scanner;

class Complex{
    double real;
    double imaginary;

    Complex(){
        real = 0.0;
        imaginary = 0.0;
    }
    Complex(double r, double i){
        real = r;
        imaginary = i;
    }
    Complex Sum(Complex c1, Complex c2){
        
        Complex c3 = new Complex();

        c3.real = c1.real + c2.real;
        c3.imaginary = c1.imaginary + c2.imaginary;

        return c3;
    }
}
public class ComplexNum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("enter real and imaginary number 1 : ");
        Complex c1 = new Complex(sc.nextDouble(), sc.nextDouble());
        System.out.print("enter real and imaginary number 2 : ");
        Complex c2 = new Complex(sc.nextDouble(), sc.nextDouble());

        Complex ans = c1.Sum(c1,c2);

        System.out.println("realsum : "+ans.real+" imaginarysum : "+ans.imaginary);

        sc.close();
    }
}
