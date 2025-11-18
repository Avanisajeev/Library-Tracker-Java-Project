import java.util.*;

class Book {
    int id;
    String title, author;
    boolean available = true;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " by " + author + (available ? " (Available)" : " (Issued)");
    }
}

class Member {
    int id;
    String name;

    Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name;
    }
}

class Loan {
    int bookId;
    int memberId;

    Loan(int bookId, int memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
    }

    @Override
    public String toString() {
        return "Book " + bookId + " issued to Member " + memberId;
    }
}

public class LibraryTracker {
    private static List<Book> books = new ArrayList<>();
    private static List<Member> members = new ArrayList<>();
    private static List<Loan> loans = new ArrayList<>();

    private static int bookCounter = 1;
    private static int memberCounter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Library Tracker ===");

        while (true) {
            System.out.println("\n1) List Books");
            System.out.println("2) Add Book");
            System.out.println("3) List Members");
            System.out.println("4) Add Member");
            System.out.println("5) Issue Book");
            System.out.println("6) Return Book");
            System.out.println("7) List Active Loans");
            System.out.println("0) Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> listBooks();
                case "2" -> addBook(sc);
                case "3" -> listMembers();
                case "4" -> addMember(sc);
                case "5" -> issueBook(sc);
                case "6" -> returnBook(sc);
                case "7" -> listLoans();
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            books.forEach(System.out::println);
        }
    }

    private static void addBook(Scanner sc) {
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();
        books.add(new Book(bookCounter++, title, author));
        System.out.println("Book added!");
    }

    private static void listMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            members.forEach(System.out::println);
        }
    }

    private static void addMember(Scanner sc) {
        System.out.print("Member name: ");
        String name = sc.nextLine();
        members.add(new Member(memberCounter++, name));
        System.out.println("Member added!");
    }

    private static void issueBook(Scanner sc) {
        System.out.print("Book ID: ");
        int bookId = Integer.parseInt(sc.nextLine());
        System.out.print("Member ID: ");
        int memberId = Integer.parseInt(sc.nextLine());

        Book b = books.stream().filter(book -> book.id == bookId).findFirst().orElse(null);
        Member m = members.stream().filter(mem -> mem.id == memberId).findFirst().orElse(null);

        if (b == null || m == null) {
            System.out.println("Invalid book or member ID.");
            return;
        }
        if (!b.available) {
            System.out.println("Book is already issued.");
            return;
        }

        b.available = false;
        loans.add(new Loan(bookId, memberId));
        System.out.println("Book issued!");
    }

    private static void returnBook(Scanner sc) {
        System.out.print("Book ID to return: ");
        int bookId = Integer.parseInt(sc.nextLine());

        Book b = books.stream().filter(book -> book.id == bookId).findFirst().orElse(null);
        if (b == null) {
            System.out.println("Invalid book ID.");
            return;
        }
        if (b.available) {
            System.out.println("This book was not issued.");
            return;
        }

        b.available = true;
        loans.removeIf(loan -> loan.bookId == bookId);
        System.out.println("Book returned!");
    }

    private static void listLoans() {
        if (loans.isEmpty()) {
            System.out.println("No active loans.");
        } else {
            loans.forEach(System.out::println);
        }
    }
}

