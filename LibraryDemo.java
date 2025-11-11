import java.util.ArrayList;
import java.util.List;

class Author {
    private String name;
    private String email;

    public Author(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void display() {
        System.out.println("Author: " + name + ", Email: " + email);
    }
}

class Book {
    private String title;
    private Author author;  

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public void display() {
        System.out.println("Book Title: " + title);
        author.display();
    }
}

class Library {
    private String name;
    private List<Book> books; 

    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public void display() {
        System.out.println("Library: " + name);
        System.out.println("Books Available:");
        for (Book b : books) {
            b.display();
            System.out.println();
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Author a1 = new Author("Chetan Bhagat", "chetan@example.com");
        Author a2 = new Author("J.K. Rowling", "jkrowling@example.com");

        Book b1 = new Book("Five Point Someone", a1);
        Book b2 = new Book("Harry Potter", a2);

        Library lib = new Library("City Central Library");
        lib.addBook(b1);
        lib.addBook(b2);

        lib.display();
    }
}
