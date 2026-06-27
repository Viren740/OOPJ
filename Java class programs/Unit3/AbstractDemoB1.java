abstract class DUExam_B{
    String examName;
    void dispExamNm(String examName){//concrete method
        this.examName=examName;
        System.out.println("exam name:"+examName);
    }
    abstract void dispResult();//without body
}
class MCQExam extends DUExam_B{
    //child class must implement all abstract()
    @Override//annotation
    void dispResult() {
        System.out.println("MCQ exam gives %");
    }
}
class PracExam extends DUExam_B{
    void dispResult() {
        System.out.println("Practical exam gives Grade");
    }
}
public class AbstractDemoB1 {
    public static void main(String[] args) {
        DUExam_B d=new DUExam();//can't create object of Abs class
        MCQExam m=new MCQExam();
        PracExam p=new PracExam();
        m.dispExamNm("MCQ");
        p.dispExamNm("Practical");
        m.dispResult();
        p.dispResult();
    }
}
