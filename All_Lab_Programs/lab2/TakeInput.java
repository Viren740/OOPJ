public class TakeInput {
    public static void main(String[] args) {
        
        byte b = Byte.parseByte(args[0]);
        short s = Short.parseShort(args[1]);
        int i = Integer.parseInt(args[2]);
        long l = Long.parseLong(args[3]);
        float f = Float.parseFloat(args[4]);
        double d = Double.parseDouble(args[5]);
        String st = "varun";
        char c = st.charAt(0);

        System.out.println("byte : "+b);
        System.out.println("short : "+s);
        System.out.println("int : "+i);
        System.out.println("long : "+l);
        System.out.println("float : "+f);
        System.out.println("double : "+d);
        System.out.println("char : "+c);
    }
}
