class AgeException extends Exception{
    AgeException(String msg){
        super(msg);
    }
}
class AgeVerification{
    void verifyAge(int age) throws AgeException{
        if(age < 18){
            throw new AgeException("age is less than 18...!");
        }
        else{
            System.out.println("Age is valid");
        }
    }
}
public class AgeExpDemo {
    public static void main(String[] args) {

        AgeVerification a = new AgeVerification();
        
        try{
            int age = Integer.parseInt(args[0]);
            a.verifyAge(age);
        }catch(AgeException e){
            System.out.println("AgeException" + e.toString());
        }

    }
}
