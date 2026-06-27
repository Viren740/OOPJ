//String Exception
public class ExceptionDemo2B {
    public static void main(String[] args) {
        String str1="abcdefg";
        String str2=null;
        try{
          // System.out.println(str1.charAt(4));
            System.out.println(str2.toLowerCase());

        }catch(StringIndexOutOfBoundsException se){
            System.out.println("String EXP:"+se.toString());
        }
        catch(NullPointerException ne){
            System.out.println("Null pointer:"+ne.toString());
        }
        catch(Exception e){
            System.out.println("Gen Exp!"+e.toString());
        }
    }
}
