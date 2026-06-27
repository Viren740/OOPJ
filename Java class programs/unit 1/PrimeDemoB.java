//Prime no.

import java.util.Scanner;

public class PrimeDemoB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter r1 & r2:");
        int r1=sc.nextInt();
        int r2=sc.nextInt();
        //prime no
        //create obj
        PrimeDemoB p=new PrimeDemoB();
        for(int i=r1;i<=r2;i++){//r1=10,r2=20
            p.findPrime(i);//call method
        }      
        
    }//main()
    void findPrime(int n){
        boolean flag=true;
        for(int i=2;i<n;i++){
            if(n%i==0){
                flag=false;
                break;
            }
        }//for
        if(flag){//if flag=true
            System.out.print(n+",");
        }
        // else{
        //     System.out.println(n+":composite");
        // }
    }//
}
