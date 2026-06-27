import java.util.Scanner;
public class assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,j,k;
        while(true){
            System.out.print("Enter mark : ");
            i = sc.nextInt();
            if (i >= 0 && i <= 100) break;
            System.out.println("Invalid marks! Please enter between 0 and 100.");
        }
         while(true){
            System.out.print("Enter mark : ");
            j = sc.nextInt();
            if (j >= 0 && j <= 100) break;
            System.out.println("Invalid marks! Please enter between 0 and 100.");
        }
         while(true){
            System.out.print("Enter mark : ");
            k = sc.nextInt();
            if (k >= 0 && k <= 100) break;
            System.out.println("Invalid marks! Please enter between 0 and 100.");
        }
        double p  = (i+j+k)/3.0;
        if(p>=40 && p<60){
            System.out.println("Percentage is : "+p);
            System.out.println("Division is : C(Pass)");
        }
        else if(p>=60 && p<80){
            System.out.println("Percentage is : "+p);
            System.out.println("Division is : B(Secondclass)");
        }
        else if(p>=80 && p<=100){
            System.out.println("Percentage is : "+p);
            System.out.println("Division is : A(First Class)");
        }
        else{
            System.out.println("Student Has Failed In Exam");
        }
        sc.close();
    }
}
