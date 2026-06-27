//loop:sum,cal oddsum & evensum
//Author:SRS
import java.util.Scanner;
public class LoopDemo2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n:");
        int n=sc.nextInt();
        int esum=0,osum=0;
        int a;
        for(int i=0;i<n;i++){
            System.out.print("enter num:");
            a=sc.nextInt();
            if(a%2==0)//even
                esum+=a;
            else
                osum+=a;
            //sum+=a;//sum=sum+a
        }
        System.out.println("odd sum:"+osum);
        System.out.println("even sum:"+esum);
    }
}
