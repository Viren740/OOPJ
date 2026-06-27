public class StringMethodA {
    public static void main(String[] args) {
        String s1="Darshan";//String Literals
        String s2=new String("Darshan");//object:Heap m/m
        String s3="Darshan";
        String s4="University";
        String s5=new String("Darshan");
    //meth-1:length()
        System.out.println("s1 length():"+s1.length());
        System.out.println("computer".length());
    //meth-2:equality 
        //never use == for string
        System.out.println("s1==s2:"+s1==s2);
        //System.out.println("s1==s5:"+s1==s5);
        //solution : meth
        System.out.println("s1.equals(s2):"+s1.equals(s2));
        //System.out.println("s1.equals(s3):"+s1.equals(s3));
        System.out.println("darshan".equalsIgnoreCase(s5));
    //meth-3 charAt(index)
        System.out.println("charAt(3):"+s1.charAt(3));
    //meth-4: substring
        System.out.println("substring(2,6):"+s1.substring(2,6));
        System.out.println(s1.substring(4));
    //meth-5:concatenation +,method:concat()
        System.out.println(s1+s4);
        System.out.println(s1.concat(s4));
    //meth-6: indexof
        System.out.println("index:"+s1.indexOf('a'));
        System.out.println("last index:"+s1.lastIndexOf('a'));
        System.out.println("index str:"+s4.indexOf("Uni"));
    //meth-7: replace
        String snew="BTechCSE";
        System.out.println(snew.replace('e','#'));
    //meth-8: uppercase & lowercase
        System.out.println("toUpperCase:"+snew.toUpperCase());
        System.out.println("toLowerCase:"+snew.toLowerCase());
        //H.W: darshan-> DaRsHaN
    }

}
