import java.util.Scanner;

class Book{
    private String author_name;

    Book(String author_name){
        this.author_name = author_name;
    }

    String getAuthor(){
        return author_name;
    }

    void display(){
        System.out.println("Main book class : ");
        System.out.println("Author name : "+ author_name);
    }
}
class book_publication extends Book{
    private String title;
    book_publication(String author_name, String title){
        super(author_name);
        this.title = title;
    }

    void display(){
        System.out.println("Book Publication : ");
        System.out.println("Author name : "+getAuthor());
        System.out.println("Title       : "+this.title);
    }
}
class paper_publication extends Book{
    private String title;
    paper_publication(String author_name, String title){
        super(author_name);
        this.title = title;
    }

    void display(){
        System.out.println("Paper Publication : ");
        System.out.println("Author name : "+getAuthor());
        System.out.println("Title       : "+this.title);
    }
}
public class BookDemo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter author name : ");
        String author = sc.nextLine().trim();

        System.out.print("enter the type (book/paper) : ");
        String type = sc.nextLine().trim();

        System.out.print("enter title : ");
        String title = sc.nextLine().trim();

        Book b;

        if(type.equalsIgnoreCase("book")){
            b = new book_publication(author, title);
        }
        else if(type.equalsIgnoreCase("paper")){
            b = new paper_publication(author, title);
        }
        else{
            System.out.println("type is not valid...!");
            sc.close();
            return;
        }
        b.display();
        sc.close();
    }
}
