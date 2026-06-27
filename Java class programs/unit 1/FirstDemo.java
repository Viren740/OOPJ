//scanning value from user
//  1)Command line argument
//  2)Scanner Class: similar to scanf
 class FirstDemo {
    public static void main(String[] args) {
        //convert String to num
        int i=Integer.parseInt(args[0]);
        int j=Integer.parseInt(args[1]);
        System.out.println("i+j:"+(i+j));
        //Integer: Wrapper class 
        float f=Float.parseFloat(args[2]);
    }
}
