import java.util.Scanner;

public class ReverseArr {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter size of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0 ; i<n ; i++){
            System.out.print("arr["+i+"] : ");
            arr[i] = sc.nextInt();
        }
        Reverse(arr);

        sc.close();
    }
    public static void Reverse(int[] arr){

        for(int i=arr.length-1 ; i>=0 ; i--){
            System.out.print(arr[i]+",");
        }
    }
}
