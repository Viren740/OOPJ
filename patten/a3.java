import java.util.Scanner;

public class a3 {
     public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        System.err.println("ENter the number of row :");
        int a = sc.nextInt();
        for(int i=0;i<=a;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.err.print(j);
            }
            System.out.println("");
        }
}
}
