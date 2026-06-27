import java.util.Scanner;

//find largest element from an Array
//sum of all elements of array
public class ArrDemo1B {
    public static void main(String[] args) 
    {
        // in Java: Array is Derived datatype
        Scanner sc = new Scanner(System.in);
        System.out.print("enter arr size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        // allocate value
        for (int i = 0; i < arr.length; i++) {
            System.out.print("enter arr[" + i + "]:");
            arr[i] = sc.nextInt();
        }
        // print Array
        for (int i = 0; i < arr.length; i++) 
            {
            System.out.println("arr[" + i + "]:" + arr[i]);
            }
        ArrDemo1B ad = new ArrDemo1B();
        int l = ad.large_ele(arr);
        System.out.println("largest ele:" + l);
    }
    // main()

    int large_ele(int[] a)
     {
        int l = a[0];
        for (int i = 0; i < a.length; i++)
             {
            if (a[i] > l)
                 {// a[]={23,45,2}
                l = a[i];
            }
        }
        return l;
    }
}
