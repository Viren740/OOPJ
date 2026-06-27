import java.util.Scanner;

class MyThread extends Thread{
    int[] row;
    int no;
    MyThread(int []a , int n){
        row = a;
        no = n;
        start();
    }
    public void run(){
        int sum=0;
        for (int i = 0; i < row.length; i++) {
            sum += row[i];
        }
        System.out.println("Sum of row "+no+" : "+sum);
    }
}
public class MatrixDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m,n;

        System.out.print("Enter number of rows : ");
        m = sc.nextInt();

        System.out.print("Enter number of cols : ");
        n = sc.nextInt();

        int[][] a = new int[m][n];

        System.out.println("Enter elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        MyThread t[] = new MyThread[m];

        for (int i = 0; i < m; i++) {
            t[i] = new MyThread(a[i], i);
            t[i].start();
        }

        sc.close();
    }
}
