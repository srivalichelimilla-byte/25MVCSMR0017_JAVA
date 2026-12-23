package LabPrograms;
class Book{
    // Instance variables
    int bookID;
    String bookName;
    String author;
    double price;
    //1.Default Constructor
    Book(){
        bookID=101;
        bookName="Unknown";
        author="unknown";
        price=0.0;
    }
    //2.parameterized Constructor(4 parameters)
    Book(int bookID,String bookName,String author,double price){
        this.bookID=bookID;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    //3.overloaded constructor(2 parameters)
    Book(int bookID,String bookName){
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }
    //4.overloaded constructor(3 parameters)
    Book(int bookID,String bookName,String author){
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }
    //Display method
    void display(){
        System.out.println("Book ID :"+bookID);
        System.out.println("Book Name :"+bookName);
        System.out.println("Autor:"+author);
        System.out.println("price:"+price);
        System.out.println("---------------------------");
    }


}

public class BookDriver {
    public static void main(String[] args){
        //1.calling Default Constructor
        Book b1 = new Book();
        //2.calling parameterized Constructor (4 parameters)
        Book b2 = new Book(102, "javaprogramming", "james gosling", 650.50);
        //3.calling Overloaded Constructor(2 parameters)
        Book b3 = new Book(103, "python programming");
        //4.calling Overloaded Constructor(3 parameters)
        Book b4 = new Book(102, "Effective Java", "Jouhua Bloch");

        //Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
