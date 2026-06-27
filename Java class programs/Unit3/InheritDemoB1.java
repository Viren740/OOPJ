class GrandParent{
    
    static final protected String surname="###";
}
class ParentB extends GrandParent{
    String pname="aaa";
    protected double balance=5000000;
    
}
class ChildB extends ParentB{
    String cname="ccc";
    void getter(){
        System.out.println(cname+":"+pname+":"+surname);
        System.out.println("balance:"+balance);
    }
}
public class InheritDemoB1 {
    public static void main(String[] args) {
        ChildB c=new ChildB();
        c.getter();
    }
}
