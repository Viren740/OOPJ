import java.util.Scanner;
public class TempConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temp in Fahrenheit : ");
        double d = sc.nextDouble();

        System.out.println("Temp in Celcius is : "+(((d-32)*5)/9.0));

        sc.close();
    }
}
