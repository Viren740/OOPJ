import java.util.Scanner;

public class a5 {
     public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        System.out.println("ENter the number of row :");
        int a = sc.nextInt();
        int z=1;
        for(int i=1;i<=a;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.err.print(z+" ");
                z++;
            }
            System.out.println("");
        }
}
}
