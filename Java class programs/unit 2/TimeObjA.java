//add two time object t3=t1+t2;
//call by reference,return object & constructor overloading
class Time_A{
    int hr,min,sec;
    Time_A(int hr,int min,int sec){
        this.hr=hr;
        this.min=min;
        this.sec=sec;
    }a
    Time_A(){//const overloading
        this.hr=0;
        this.min=0;
        this.sec=0;
    }
    Time_A addTime(Time_A t1,Time_A t2){//passed 6 val
        this.sec=t1.sec+t2.sec;
        this.min=t1.min+t2.min;
        this.hr=t1.hr+t2.hr;
        if(sec>60){
            this.min=this.min+this.sec/60;
            this.sec=this.sec%60;
        }
        if(min>60){
            this.hr=this.hr+this.min/60;
            this.min=this.min%60;
        }
        //System.out.println(this.hr+":"+this.min+":"+this.sec);
        return this;//hr,min,sec
    }
}
public class TimeObjA {
    public static void main(String[] args) {
        Time_A t1=new Time_A(10,120,66);
        Time_A t2=new Time_A(0, 3,2);
        Time_A t3=new Time_A();
        t3=t3.addTime(t1, t2);
        System.out.println(t3.hr+"::"+t3.min+"::"+t3.sec);
    }
}
