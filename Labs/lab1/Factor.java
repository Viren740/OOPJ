
import java.util.Scanner;

public class Factor 
{
    public static void main(String[] args)
    {
        System.out.println("Enter the number : ");
        int n = Integer.parseInt(args[0]);
        int i;
        Scanner sc = new Scanner(System.in);
        System.out.println("The factors are: ");
        for (i = 1; i <= n; i++) 
            {
            if (n % i == 0) 
                {
                    System.out.println(i);
                }
        }
    }
}
