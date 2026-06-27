import java.util.Scanner;

public class a2 {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        System.err.println("ENter the number of row :");
        int a = sc.nextInt();
         for(int i=0;i<=a;i++)
        {
            for(int j=4;j>=i-1;j--)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print(" "+i);
            }
            System.out.println();
        }
    }
}
