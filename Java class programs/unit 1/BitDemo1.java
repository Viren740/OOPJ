public class BitDemo1 {
    public static void main(String[] args) {
        int a=60;
        int b=13;
        System.out.println("a:"+Integer.toBinaryString(a));
        System.out.println("b:"+Integer.toBinaryString(b));
        System.out.println("a&b:"+(a&b)+":"+Integer.toBinaryString(a&b));
        System.out.println("a|b:"+(a|b)+":"+Integer.toBinaryString(a|b));
        System.out.println("a^b:"+(a^b)+":"+Integer.toBinaryString(a^b));
        System.out.println("1:"+Integer.toBinaryString(1));
        System.out.println("-1:"+Integer.toBinaryString(-1));
        System.out.println("~60:"+Integer.toBinaryString(~60));
        System.out.println("6<<1:"+(6<<1)+":"+Integer.toBinaryString(6<<1));
        System.out.println("6>>1:"+(6>>1)+":"+Integer.toBinaryString(6>>1));
        int c=-1;
        System.out.println("c>>16:"+(c>>16)+":"+Integer.toBinaryString(c>>16));
        System.out.println("c>>>16:"+(c>>>16)+":"+Integer.toBinaryString(c>>>16));
        
    }
}
