//Wrapper class
public class WrapperDemoA {
    public static void main(String[] args) {
        //int
        
        // Integer i=10;
        // Integer j=new Integer("10");
        // Double d=67.856;//double d=67.856
        // Byte b=45;
        // Long l=578l;
        // Float f=56.8f;
        // Character ch='a';
        // System.out.println(i.equals(j));

        //autoboxing:primitive->Object
        int p_i=100;
        Integer obj_i=p_i;//autoboxing: auto converted
        System.out.println("primitive:"+p_i);
        System.out.println("Object:"+obj_i);
        //unboxing:Object to primitiive
        Integer obj2=200;
        int i2=obj2;//unboxing: auto converted
        System.out.println(obj2);
        System.out.println(i2);

    }
}
