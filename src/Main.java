// Import ArrayList to store multiple books
import java.util.ArrayList;

// Import Scanner to read user input
import java.util.Scanner;

/*
 * Book class
 * Represents a single book in the library
 */
class Book {

    // Unique ID of the book
    private int id;

    // Title of the book
    private String title;

    // Author of the book
    private String author;

    // Publication year
    private int year;

    // Whether the book is borrowed or not
    private boolean borrowed;

    /*
     * Constructor
     */
    public Book(int id, String title, String author, int year) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;

        // New books are available by default
        this.borrowed = false;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Getter for author
    public String getAuthor() {
        return author;
    }

    // Getter for year
    public int getYear() {
        return year;
    }

    // Check whether book is borrowed
    public boolean isBorrowed() {
        return borrowed;
    }

    // Mark book as borrowed
    public void borrowBook() {
        borrowed = true;
    }

    // Mark book as returned
    public void returnBook() {
        borrowed = false;
    }

    // Display book information
    @Override
    public String toString() {

        return "\nBook ID: " + id +
                "\nTitle: " + title +
                "\nAuthor: " + author +
                "\nYear: " + year +
                "\nStatus: " + (borrowed ? "Borrowed" : "Available");
    }
}

/*
 * Library class
 */
class Library {

    // Store all books
    private ArrayList<Book> books = new ArrayList<>();

    /*
     * Add a new book
     */
    public void addBook(Scanner scanner) {

        System.out.println("\n===== ADD BOOK =====");

        System.out.print("Enter Book ID: ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author: ");
        String author = scanner.nextLine();

        System.out.print("Enter Year: ");
        int year = scanner.nextInt();

        Book book = new Book(id, title, author, year);

        books.add(book);

        System.out.println("\nBook added successfully.");
    }

    /*
     * View all books
     */
    public void viewBooks() {

        System.out.println("\n===== ALL BOOKS =====");

        if (books.isEmpty()) {

            System.out.println("No books available.");

            return;
        }

        for (Book book : books) {

            System.out.println(book);
            System.out.println("----------------------");
        }
    }

    /*
     * Search a book by ID
     */
    public void searchBook(Scanner scanner) {

        System.out.print("Enter Book ID to search: ");

        int id = scanner.nextInt();

        for (Book book : books) {

            if (book.getId() == id) {

                System.out.println("\nBook Found:");
                System.out.println(book);

                return;
            }
        }

        System.out.println("Book not found.");
    }

    /*
     * Delete a book
     */
    public void deleteBook(Scanner scanner) {

        System.out.print("Enter Book ID to delete: ");

        int id = scanner.nextInt();

        for (Book book : books) {

            if (book.getId() == id) {

                books.remove(book);

                System.out.println("Book deleted successfully.");

                return;
            }
        }

        System.out.println("Book not found.");
    }

    /*
     * Borrow a book
     */
    public void borrowBook(Scanner scanner) {

        System.out.print("Enter Book ID to borrow: ");

        int id = scanner.nextInt();

        for (Book book : books) {

            if (book.getId() == id) {

                if (book.isBorrowed()) {

                    System.out.println("Book already borrowed.");

                } else {

                    book.borrowBook();

                    System.out.println("Book borrowed successfully.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    /*
     * Return a book
     */
    public void returnBook(Scanner scanner) {

        System.out.print("Enter Book ID to return: ");

        int id = scanner.nextInt();

        for (Book book : books) {

            if (book.getId() == id) {

                if (!book.isBorrowed()) {

                    System.out.println("Book is already available.");

                } else {

                    book.returnBook();

                    System.out.println("Book returned successfully.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }
}

/*
 * Main class
 */
public class Main {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner scanner = new Scanner(System.in);

        // Create Library object
        Library library = new Library();

        System.out.println("\n================================");
        System.out.println("     LIBRARY MANAGEMENT");
        System.out.println("================================");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Search Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Borrow Book");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");
        System.out.println("================================");

        System.out.print("Choose option: ");

        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                library.addBook(scanner);
                break;

            case 2:
                library.viewBooks();
                break;

            case 3:
                library.searchBook(scanner);
                break;

            case 4:
                library.deleteBook(scanner);
                break;

            case 5:
                library.borrowBook(scanner);
                break;

            case 6:
                library.returnBook(scanner);
                break;

            case 7:
                System.out.println("Goodbye!");
                break;

            default:
                System.out.println("Invalid option.");
                break;
        }

        System.out.println("\nProgram Finished.");

        scanner.close();
    }
}