//StringBuffer class:mutable, String:immutable
public class StrBufferA {
    public static void main(String[] args) {
        String s=new String("Hello");
        StringBuffer sbuf=new StringBuffer("World");
        
        //String is immutable
        System.out.println("original String:"+s);
        System.out.println("concat:"+s.concat(" java"));
        System.out.println("after concat:"+s);
        //StringBuffer is mutable
        System.out.println("original sb:"+sbuf);
        //meth-1:append
        System.out.println("append:"+sbuf.append(" of Java"));
        System.out.println("after append:"+sbuf);
        //meth-2:insert
        System.out.println("insert #:"+sbuf.insert(2,"###"));
        System.out.println(sbuf);
        //meth-3:replace
        System.out.println("replace:"+sbuf.replace(2,5,"***"));
        //meth-4:del
        System.out.println("delete:"+sbuf.delete(2,5));
        //meth-5:reverse
        System.out.println(sbuf.reverse());
        //StringBuilder is mutable
        StringBuilder build=new StringBuilder("hello builder");
        System.out.println(build.append("How r u?"));
        System.out.println(build);

    }

}
