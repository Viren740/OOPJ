package labpro;
import  java.util.Scanner;
public class copy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n= ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("enter ele= ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("arr["+i+"]=  "+arr[i]);
        }
        int arr2[]=new int[arr.length];
        System.out.println("COPIED ARRAY");
        
        for(int i=0;i<arr.length;i++)

        {
            arr2[i]=arr[i];
            
            
        }
        for(int i=0;i<arr2.length;i++)

        {
           System.out.println("arr2["+i+"]= "+arr2[i]);
            
            
        }

        
        



        
    }
    
}
