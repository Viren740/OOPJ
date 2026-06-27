import java.util.Scanner;
public class AreaOfRectangle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length : ");
        int l = sc.nextInt();
        System.out.print("Enter breadth : ");
        int b = sc.nextInt();

        System.out.println("Area of Rectangle is : "+(l*b));

        sc.close();
    }
}
