import java.util.ArrayList;

public class Library {
    private ArrayList<String> books;
 
    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(String bookTitle) {
        books.add(bookTitle);
        System.out.println("'" + bookTitle + "' has been added to the library.");
    }

    public void removeBook(String bookTitle) {
        if (books.remove(bookTitle)) {
            System.out.println("'" + bookTitle + "' has been removed from the library.");
        } else {
            System.out.println("'" + bookTitle + "' was not found in the library.");
        }
    }

    public void displayBooks() {
        System.out.println("\n--- Library Collection ---");
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            for (String book : books) {
                System.out.println("- " + book);
            }
        }
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
  
        Library library = new Library();

   
        library.addBook("Robinhood Pinoy");
        library.addBook("1984");
        library.addBook("The great Students");
        library.displayBooks();
        library.removeBook("1984");
        library.displayBooks();
    }
}
