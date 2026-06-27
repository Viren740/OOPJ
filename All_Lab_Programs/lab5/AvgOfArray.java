import java.util.Scanner;

public class AvgOfArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter size of array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        for(int i=0 ; i<size ; i++)
            {
            System.out.print("arr["+i+"] : ");
            arr[i] = sc.nextInt();
        }

        double avg = Average(arr);
        System.out.println("Average of array is : "+avg);
 
        sc.close();
    }
    public static double Average(int[] arr){
        double avg=0;

        double sum=0;

        for(int i=0 ; i<arr.length ; i++){
            sum += arr[i];
        }
        
        avg = sum/arr.length;

        return avg;
    }
}
