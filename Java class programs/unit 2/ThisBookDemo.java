//this keyword
class  BookA {
    int isbn;
    String title;
    String author;
    BookA(int isbn,String title,String author){
        //implementing "this"
        this.isbn=isbn;
        this.title=title;
        this.author=author;
    }
    void dispBook(){//getter()
        System.out.println(isbn+":"+title+":"+author);
    }
    
}
public class ThisBookDemo {
    public static void main(String[] args) {
        BookA b1=new BookA(111,"JavaFundamental", "HShield");
        BookA b2=new BookA(222, "PointersC", "yKanetkar");
        b1.dispBook();
        b2.dispBook();
    }
}
