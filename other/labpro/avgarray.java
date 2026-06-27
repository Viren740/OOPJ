package labpro;
import  java.util.Scanner;
public class avgarray {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("enter size= ");
      int size=sc.nextInt();

      int arr[]=new int[size];
      int sum=0;
      int avg;
      
      for(int i=0;i<arr.length;i++)
      {
        System.out.println("enter element= ");
        arr[i]=sc.nextInt();
      }

        for(int i=0;i<arr.length;i++)
      {
        sum=sum+arr[i];
        
        
        
      }
              System.out.println("sum= "+sum);
              System.out.println("avg= "+(sum/arr.length));

        

      }
      

    }
    

