import java.util.Scanner;
public class a4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the number of row :");
        int n = sc.nextInt();
          for(int i=1;i<=n;i++)
        {
                for(int j=1;j<=n-i;j++)
        {
           System.err.print(j);
        }
          System.out.println();
        }
    }
    
}