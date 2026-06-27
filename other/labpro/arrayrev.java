package labpro;
import java.util.Scanner;
public class arrayrev {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size= ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("enter ele= ");
            arr[i]=sc.nextInt();
        }
        System.out.println("NORMAL ORDER");
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("arr["+i+"]=  "+arr[i]);
        }
        System.out.println("REVERCE ORDER");
        for(int i=arr.length-1;i>=0;i--)
        {
            System.out.println("arr["+i+"]=   "+arr[i]);
        }
    }
}
