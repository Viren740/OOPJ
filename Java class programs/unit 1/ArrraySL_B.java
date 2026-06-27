//find 2nd largest ele
//1.Sort,2:remove dup ele,3.copy array,4 find 2nd largest
public class ArrraySL_B {
    public static void main(String[] args) {
        int[] a={22,33,55,55,22};
        System.out.println("original array:");
        for (int i : a) {
            System.out.print(i+",");
        }
        ArrraySL_B ab=new ArrraySL_B();
        a=ab.bsort(a);
        System.out.println("sorted array:");
        for (int i : a) {
            System.out.print(i+",");
        } 
        ab.removeDup(a);     

    }//main
    int[] bsort(int[] a){
        int temp;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length-1;j++){
                if(a[j]<a[j+1]){
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        return a;
    }//sort
    void removeDup(int[] a){
        int[] temp=new int[a.length];
        int j=0,dup=0;//{55,33,22};
        for (int i = 0; i < a.length-1; i++) {
            if(a[i]!=a[i+1]){
                //copy arr ele
                temp[j++]=a[i];
            }
            else{
                dup++;
            }
        }
        //for last ele
        temp[j]=a[a.length-1];
        System.out.println("unique elements:");
        for (int i : temp) {
            System.out.print(i+",");
        }
        //now create unique ele array 
        int[] uniq=new int[a.length-dup];
        for (int i = 0; i < uniq.length; i++) {
            uniq[i]=temp[i];
        }
        System.out.println("unique elements:");
        for (int i : uniq) {
            System.out.print(i+",");
        }
        System.out.println();
        System.out.println("2nd largest ele:"+uniq[1]);
    }
}
