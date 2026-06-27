//Cricket Scoreboard application

import java.util.Scanner;

public class CricketAppB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter over:");
        int over=sc.nextInt();
        int ball=6;
        int totRun=0;
        int run[][]=new int[over][ball];
        for(int i=0;i<over;i++){
            for(int j=0;j<ball;j++){
                System.out.print("enter run["+i+"]["+j+"]:");
                run[i][j]=sc.nextInt();
                totRun+=run[i][j];
            }
        }
        System.out.println("Total run:"+totRun);
        double avg=totRun/(double)run.length;
        System.out.println("run rate:"+avg);
    }
}
