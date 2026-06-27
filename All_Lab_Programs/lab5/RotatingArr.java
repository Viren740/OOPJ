import java.util.Scanner;

public class RotatingArr {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("enter size of array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i=0 ; i<size ; i++){
            System.out.print("arr["+i+"] : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("original array : ");
        for(int i=0 ; i<size ; i++){
            System.out.print(arr[i]+",");
        }

        System.out.println();
        System.out.print("Enter no. of rotaton : ");
        int pivot = sc.nextInt();

        int[] a = RotateArr(arr, pivot);

        System.out.println("Rotated array : ");
        for(int i=0 ; i<size ; i++){
            System.out.print(a[i]+",");
        }

        System.out.println();
        System.out.print("Enter target element : ");
        int tr = sc.nextInt();

        int e = TargetEle(a, tr);
        if(e == 0){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element "+tr+" is found at index "+e);
        }

        sc.close();
    }//main

    public static int[] RotateArr(int[] arr, int pivot){
        
        for(int i=0 ; i<pivot ; i++){
            int temp = arr[0];
            for(int j=0 ; j<arr.length-1 ; j++){
                arr[j] = arr[j+1];
            }
            arr[arr.length-1] = temp;
        }

        return arr;
    }

    public static int TargetEle(int[] a,int target){
        for(int i=0 ; i<a.length ; i++){
            if(a[i] == target){
                return i;
            }  
        }
        return -1;
    }
}