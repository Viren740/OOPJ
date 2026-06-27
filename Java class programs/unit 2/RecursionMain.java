import java.util.Scanner;
 class FactA{
    int calFact(int n){
        if(n==1)
            return 1;
        else
            return n*calFact(n-1);//recursion
    }
}
public class RecursionMain {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n:");
        int n=sc.nextInt();
        FactA f=new FactA();
        int ans=f.calFact(n);
        System.out.println(n+"!="+ans);
    }
}
