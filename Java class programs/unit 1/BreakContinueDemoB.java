//Break & continue statement:add of all +ve no
import java.util.Scanner;
public class BreakContinueDemoB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n");
        int n=sc.nextInt();
        int sum=0,a;
        for(int i=0;i<n;i++){
            System.out.print("enter num:");
            a=sc.nextInt();
            if(a<0){//5,3,-2,4,1
                //break;//break the loop
                //continue;//incr iteration
                //can't write anything after continue
            }
            sum+=a;5+3+
        }
        System.out.println("sum="+sum);
    }
}
