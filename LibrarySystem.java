import java.util.ArrayList;
import java.util.Scanner;

// Model class representing an individual book
class Book {
    private String id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    public void setIssued(boolean issued) { this.isIssued = issued; }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author + " | Status: " + (isIssued ? "Issued" : "Available");
    }
}

// Model class representing a library student member
class Student {
    private String id;
    private String name;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Student ID: " + id + " | Name: " + name;
    }
}

// Controller class to handle library functionality
class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book successfully added!");
    }

    public void registerStudent(Student student) {
        students.add(student);
        System.out.println("Student successfully registered!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library inventory.");
            return;
        }
        System.out.println("\n--- Library Books Inventory ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No registered students found.");
            return;
        }
        System.out.println("\n--- Registered Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void issueBook(String bookId) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(bookId)) {
                if (!b.isIssued()) {
                    b.setIssued(true);
                    System.out.println("Success: Book '" + b.getTitle() + "' has been issued.");
                    return;
                } else {
                    System.out.println("Error: This book is already issued to someone else.");
                    return;
                }
            }
        }
        System.out.println("Error: Book ID not found in inventory.");

    }

    public void returnBook(String bookId) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(bookId)) {
                if (b.isIssued()) {
                    b.setIssued(false);
                    System.out.println("Success: Book '" + b.getTitle() + "' has been returned.");
                    return;
                } else {
                    System.out.println("Error: This book was not issued out.");
                    return;
                }
            }
        }
        System.out.println("Error: Book ID not found in inventory.");
    }
}

// Main operational driver class
public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        // Seeding initial sample inventory data
        library.addBook(new Book("B001", "Effective Java", "Joshua Bloch"));
        library.addBook(new Book("B002", "Clean Code", "Robert C. Martin"));
        library.registerStudent(new Student("S101", "Alice Smith"));

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add a New Book");
            System.out.println("2. Register a New Student");
            System.out.println("3. Display All Books");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Issue a Book");
            System.out.println("6. Return a Book");
            System.out.println("7. Exit Application");
            System.out.print("Please enter choice selection (1-7): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear scanner input buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID Code: ");
                    String bId = scanner.nextLine();
                    System.out.print("Enter Book Title Name: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(bId, title, author));
                    break;
                case 2:
                    System.out.print("Enter Student ID Card Number: ");
                    String sId = scanner.nextLine();
                    System.out.print("Enter Full Student Name: ");
                    String sName = scanner.nextLine();
                    library.registerStudent(new Student(sId, sName));
                    break;
                case 3:
                    library.displayBooks();
                    break;
                case 4:
                    library.displayStudents();
                    break;
                case 5:
                    System.out.print("Enter Book ID to Issue: ");
                    String issueId = scanner.nextLine();
                    library.issueBook(issueId);
                    break;
                case 6:
                    System.out.print("Enter Book ID to Return: ");
                    String returnId = scanner.nextLine();
                    library.returnBook(returnId);
                    break;
                case 7:
                    System.out.println("Shutting down system. Goodbye!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid entry. Please pick between option numbers 1 through 7.");
            }
        }
    }
}
