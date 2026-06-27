//stack implementation using Interface
interface Stack_B{
    void push(int p);//insert element
    int pop();//del element
}
class CreateStackB implements Stack_B{
    int[] myStack;
    int tos;//pointern to top of stack
    CreateStackB(int size){
        myStack=new int[size];
        tos=-1;
    }
    public void push(int p){
        myStack[++tos]=p;
    }
    public int pop(){
        return myStack[tos--];
    }
}
public class StackImplDemo {
    public static void main(String[] args) {
        CreateStackB st1=new CreateStackB(8);
        CreateStackB st2=new CreateStackB(5);
        for(int i=1;i<=8;i++){
            st1.push(i);
        }
        for(int i=1;i<=5;i++){
            st2.push(i);
        }
        //pop ele
        System.out.println("Stack 1");
        for(int i=1;i<=8;i++){
            System.out.println(st1.pop());
        }
        System.out.println("Stack 2");
        for(int i=1;i<=5;i++){
            System.out.println(st2.pop());
        }
    }
}
