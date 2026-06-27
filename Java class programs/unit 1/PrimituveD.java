public class PrimituveD {
    public static void main(String[] args) {
        byte b=20;
        System.out.println("Byte.SIZE:"+Byte.SIZE/8+" byte");
        System.out.println("Byte Range:"+Byte.MIN_VALUE+" to "+Byte.MAX_VALUE);
        System.out.println("Integer.SIZE:"+Integer.SIZE/8+" byte");
        System.out.println("Int Range:"+Integer.MIN_VALUE+" to "+Integer.MAX_VALUE);
        System.out.println("double size:"+Double.SIZE/8);
        System.out.println("double range:"+Double.MIN_VALUE+" to "+Double.MAX_VALUE);
        //char
        System.out.println("Character.SIZE:"+Character.SIZE/8);
        System.out.println("char range:"+(int)Character.MIN_VALUE+" to "+(int)Character.MAX_VALUE);
    }
}
