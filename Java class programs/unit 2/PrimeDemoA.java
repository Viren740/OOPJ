import java.util.Scanner;
public class PrimeDemoA 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        PrimeDemoA p=new PrimeDemoA();
        for(int i=100;i<=999;i++)
        {
            p.primeA(i); 
        }            
    }
    void primeA(int n)
    {
        boolean flag=true;
        for(int i=2;i<n;i++)
            {
            if(n%i==0)
            {
                flag=false;
                break;
            }
        }
        if(flag)
        {
            System.out.print(n+",");
        }
     
    }

}
