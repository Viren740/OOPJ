//rotation of array
//{1,2,3,4,5}->{2,3,4,5,1}->{3,4,5,1,2}
public class RotateArrayB {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        System.out.println("original array");
        for (int i : a) {
            System.out.print(i+",");
        }
        //create obj
        RotateArrayB r=new RotateArrayB();
        int n=3;
        a=r.rotateArr(a,n);
        System.out.println("rotated array by 1");
        for (int i : a) {
            System.out.print(i+",");
        }
    }//main
    int[] rotateArr(int[] a,int n){
        int temp;
       for(int j=0;j<n;j++){
              temp=a[0];
            for (int i = 0; i < a.length-1; i++) {
                a[i]=a[i+1];            
            }
            //for last ele
            a[a.length-1]=temp;
       }
        return a;
    }
}
