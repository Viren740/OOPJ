//Array of object

import java.util.Scanner;

class EmpA{
    int empID;
    double salary;
    EmpA(int empID,double salary){
        this.empID=empID;
        this.salary=salary;
    }
    void getter(){
        System.out.println(empID+":salary:"+salary);
    }
}
public class ArrofObjA {

    public static void main(String[] args) {
        //int[] arr=new int[size]
        Scanner sc=new Scanner(System.in);
        System.out.print("enter no. of emp:");
        int size=sc.nextInt();
          EmpA[] e=new EmpA[size];
        int empid;
        double sal;
        for (int i = 0; i < e.length; i++) {
            System.out.print("enter empid& sal:");
            // empid=sc.nextInt();
            // System.out.print("enter sal:");
            // sal=sc.nextDouble();
            e[i]=new EmpA(sc.nextInt(), sc.nextDouble());
        }
        //missing code for getter()
        for (int i = 0; i < e.length; i++) {
            e[i].getter();
        }

        //   e[0].getter();
        //   e[1].getter();
        //   e[2].getter();
    }
}