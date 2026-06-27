import java.util.Scanner;

public class SumOfArray{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter size of array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i=0 ; i<size ; i++){
            System.out.print("arr["+i+"] : ");
            arr[i] = sc.nextInt();
        }

        int sum = SumArray(arr);
        System.out.println("Sum of array is : "+sum);

        sc.close();
    }

    public static int SumArray(int[] arr){
        int sum=0;

        for(int i=0 ; i<arr.length ; i++){
            sum += arr[i];
        }

        return sum;
    }
}