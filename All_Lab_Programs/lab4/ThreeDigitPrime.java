public class ThreeDigitPrime {
    public static void main(String[] args) {
        
        ThreeDig();

    }
    public static void ThreeDig(){
        int flag = 0;
        System.out.println("three digit prime numbers are : ");
        for(int i=100 ; i<1000 ; i++){
        flag = 0;
            for(int j=2 ; j<=i/2 ; j++){
                 if((i%j) == 0){
                    flag = 1;
                    break;
                }
            }
            if(flag == 0){
                System.out.println(i);
            }
        }
        
    } 
}
