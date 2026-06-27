import java.util.Scanner;

public class a14 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("ENter the number of row :");
        int a = sc.nextInt();
          for(int i=0;i<=a;i++)
        {
            for(int j=a;j>=i-1;j--)
            {
                System.out.print(" ");
            }
            for(int k=0;k<=i;k++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        }
    }

