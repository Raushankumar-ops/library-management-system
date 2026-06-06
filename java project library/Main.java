import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void displayBookInfo() {
        String status = isAvailable ? "Available" : "Not Available";
        System.out.println("Title: " + title + " | Author: " + author + " | Status: " + status);
    }
}

class Library {
    private Book[] books;

    public Library() {
        books = new Book[] {
            new Book("Java Basics", "John Doe"),
            new Book("Data Structures", "Jane Smith"),
            new Book("OOP Principles", "Alan Turing")
        };
    }

    public void displayAllBooks() {
        System.out.println("\n--- Library Collection ---");
        for (Book book : books) {
            book.displayBookInfo();
        }
    }

    public void searchBook(String title) {
        System.out.println("\nSearching for \"" + title + "\":");
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.displayBookInfo();
                return;
            }
        }
        System.out.println("Book not found in the library.");
    }

    public void issueBook(String title) {
        System.out.println("\nIssuing Book: " + title);
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book issued successfully.");
                } else {
                    System.out.println("Book is already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found. Cannot issue.");
    }

    public void returnBook(String title) {
        System.out.println("\nReturning Book: " + title);
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("This book was not issued. It is already in the library.");
                }
                return;
            }
        }
        System.out.println("Book does not belong to this library.");
    }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Search a Book");
            System.out.println("3. Issue a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid choice. Please enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;
                case 2:
                    System.out.print("Enter book title to search: ");
                    String searchTitle = scanner.nextLine();
                    library.searchBook(searchTitle);
                    break;
                case 3:
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = scanner.nextLine();
                    library.issueBook(issueTitle);
                    break;
                case 4:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = scanner.nextLine();
                    library.returnBook(returnTitle);
                    break;
                case 5:
                    System.out.println("Exiting the system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}