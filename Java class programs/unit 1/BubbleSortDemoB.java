import java.util.Scanner;

public class BubbleSortDemoB {
    public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        System.out.print("size of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++)
        {
            System.out.print("enter a["+i+"]");
            arr[i]=sc.nextInt();
        }

        BubbleSortDemoB b=new BubbleSortDemoB();

         arr = b.bSort(arr);
        System.out.println("sorted array");
        for (int i = 0 ; i<arr.length;i++) 
        {
            System.out.print(i+",");
        }
    }//main
    int[] bSort(int[] arr)
    {
        int temp;
        for(int i=0;i<arr.length;i++)
            {
            for(int j=0;j<arr.length-1;j++)
                {
                if(arr[j]<arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
}
