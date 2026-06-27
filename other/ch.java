
import java.util.Scanner;

public class ch{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of chocklate : ");
        int n = sc.nextInt();
        System.out.println("Enter the price of chocklate : ");
        int m = sc.nextInt();
        System.out.println("Enter the exchange offer of wrapper  : ");
        int k = sc.nextInt();

        int ch =  m / n;
        int wr = ch;

        while (wr >= k)
        {
            int extra = wr / k;
            ch = ch + extra ;
            wr = extra + ( wr % k );
        }
        System.out.println(ch);
       }   
}