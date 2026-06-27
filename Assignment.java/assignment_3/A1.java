
import java.util.Scanner;

public class A1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the " + n + " elements : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        A1 dd = new A1();
        dd.multipyArr(arr);
        dd.reverseArray(arr);
        dd.avgArray(arr);
        dd.largeElement(arr);
        dd.SumOfArray(arr);
        dd.sortArray(arr);
    }

    void SumOfArray(int arr[]) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Sum of elements is : " + sum);
        System.out.println("");
    }

    void multipyArr(int arr[]) {
        int mlt = 1;
        for (int i = 0; i < arr.length; i++) {
            mlt = mlt * arr[i];
        }
        System.out.println("Multiplication of elements is : " + mlt);
        System.out.println("");
    }

    void reverseArray(int arr[]) {
        int n = arr.length;
        System.out.print("reverse array is :");
        for (int i = n -1 ; i >= 0; i--) 
            {
            System.out.print(" " + arr[i]);
        }
    }
    void avgArray(int arr[]) {
        System.out.println("");
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        int n = arr.length;
        int avg = sum / n;
        System.out.println("Avg is : " + avg);
        System.out.println("");

    }

    void largeElement(int arr[]) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Largest element is : " + max);
        System.out.println("");
    }

    void smallElement(int arr[]) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("smallest element in a array is : " + min);
        System.out.println("");
    }

    void sortArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted array is : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }

}
