import java.util.Scanner;

public class CopyArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter n of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0 ; i<arr.length ; i++)
            {
            System.out.print("arr["+i+"] : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array : ");
        for (int i=0 ; i<n ; i++) {
            System.out.print(arr[i]+",");
        }
        System.out.println();
        Copy(arr);
    

    }
     static void Copy(int[] arr){
        int[] a = new int[arr.length];

        for(int i=0 ; i<arr.length ; i++)
            {
            a[i] = arr[i];
        }

        System.out.println("Copied array : ");
        for (int i=0 ; i<arr.length ; i++) {
            System.out.print(a[i]+",");
        }
    }
}
