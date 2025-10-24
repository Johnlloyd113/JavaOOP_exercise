import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getIsbn() {
        return isbn;
    }
  
    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println();
    }
}

public class BookCollection {
    
    private ArrayList<Book> books = new ArrayList<>();

   
    public void addBook(Book book) {
        books.add(book);
        System.out.println(" Book added: " + book.getTitle());
    }

    
    public void removeBook(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println(" Book removed: " + title);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(" Book not found: " + title);
        }
    }
 
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("📚 No books in the collection.");
        } else {
            System.out.println("\n--- Book Collection ---");
            for (Book book : books) {
                book.displayBook();
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BookCollection collection = new BookCollection();

        while (true) {
            System.out.println("\n===== Book Collection Menu =====");
            System.out.println("1. Add a Book");
            System.out.println("2. Remove a Book");
            System.out.println("3. View All Books");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = input.nextLine();
                    System.out.print("Enter author name: ");
                    String author = input.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = input.nextLine();

                    Book newBook = new Book(title, author, isbn);
                    collection.addBook(newBook);
                    break;

                case 2:
                    System.out.print("Enter the title of the book to remove: ");
                    String removeTitle = input.nextLine();
                    collection.removeBook(removeTitle);
                    break;

                case 3:
                    collection.displayAllBooks();
                    break;

                case 4:
                    System.out.println(" Exiting program...");
                    input.close();
                    return;

                default:
                    System.out.println(" Invalid choice. Please try again.");
            }
        }
    }
}