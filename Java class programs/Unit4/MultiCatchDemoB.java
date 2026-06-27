//try with multiple catch
public class MultiCatchDemoB {
    public static void main(String[] args) {
        int a=20,b=30;
        int arr[]={5,6,89};
        try{
            int ans=a/b;
            System.out.println("ans:"+(a/b));
            System.out.println(arr[1]);

        }
        catch(ArithmeticException e)
        {
            System.out.println("In Catch:"+e.toString());
        }
        catch(ArrayIndexOutOfBoundsException ae)
        {
            System.out.println("Array Exp!"+ae.toString());
        }
        catch(Exception e)
        {
            System.out.println("Gen Exp:"+e.toString());
        }
        finally
        {
            System.out.println("finally always exe");
        }
    }
}
