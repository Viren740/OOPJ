import java.util.Scanner;

public class StudentMarks{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("enter marks of 1st subj : ");
        int m1 = sc.nextInt();
        System.out.print("enter marks of 2nd subj : ");
        int m2 = sc.nextInt();
        System.out.print("enter marks of 3rd subj : ");
        int m3 = sc.nextInt();
        System.out.print("enter marks of 4th subj : ");
        int m4 = sc.nextInt();
        System.out.print("enter marks of 5th subj : ");
        int m5 = sc.nextInt();

        int sum = 0;

        sum = m1+m2+m3+m4+m5;

        // StudentMarks avgs = new StudentMarks();
        double pr = marks(sum);

        if(pr >= 60){
            System.out.println("precentage : "+ pr);
            System.out.println("division : First");
        }
        else if(pr >= 50 ){
            System.out.println("precentage : "+ pr);
            System.out.println("division : Second");
        }
        else if(pr >= 40 ){
            System.out.println("precentage : "+ pr);
            System.out.println("division : Third");
        }
        else{
            System.out.println("precentage : "+pr);
            System.out.println("division : Fail");
        }

        sc.close();
    }
    public static double marks(int s){
        double avg;
        avg = s/5.0;
        return avg;
    }
}