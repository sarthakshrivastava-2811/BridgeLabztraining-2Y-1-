package project;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Book {
    private String isbn;
    private String title;
    private String author;
    private String category;
    private int totalCopies;
    private int availableCopies;
    private Queue<String> reservationQueue;

    public Book(String isbn, String title, String author, String category, int totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.reservationQueue = new LinkedList<>();
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getAvailableCopies() { return availableCopies; }
    public Queue<String> getReservationQueue() { return reservationQueue; }

    public boolean issueBook() {
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }

    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }

    public void addReservation(String memberId) {
        if (!reservationQueue.contains(memberId)) {
            reservationQueue.offer(memberId);
        }
    }

    @Override
    public String toString() {
        return String.format("ISBN: %-10s | Title: %-25s | Author: %-18s | Category: %-12s | Available: %d/%d | Waitlist: %d",
                isbn, title, author, category, availableCopies, totalCopies, reservationQueue.size());
    }
}

class Member {
    private String memberId;
    private String name;
    private int maxBorrowLimit;
    private List<String> borrowedIsbns;

    public Member(String memberId, String name, boolean isFaculty) {
        this.memberId = memberId;
        this.name = name;
        this.maxBorrowLimit = isFaculty ? 5 : 3;
        this.borrowedIsbns = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public int getMaxBorrowLimit() { return maxBorrowLimit; }
    public List<String> getBorrowedIsbns() { return borrowedIsbns; }

    public boolean canBorrow() {
        return borrowedIsbns.size() < maxBorrowLimit;
    }

    @Override
    public String toString() {
        return String.format("ID: %-8s | Name: %-20s | Books Borrowed: %d/%d",
                memberId, name, borrowedIsbns.size(), maxBorrowLimit);
    }
}

class Transaction {
    private String transactionId;
    private String memberId;
    private String isbn;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double finePaid;

    public Transaction(String transactionId, String memberId, String isbn, int loanDays) {
        this.transactionId = transactionId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(loanDays);
    }

    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returnDate != null; }

    public double calculateFine(LocalDate actualReturnDate) {
        if (actualReturnDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, actualReturnDate);
            return overdueDays * 10.0;
        }
        return 0.0;
    }

    public double completeReturn(LocalDate actualReturnDate) {
        this.returnDate = actualReturnDate;
        this.finePaid = calculateFine(actualReturnDate);
        return this.finePaid;
    }
}

class LibraryManager {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private int txnCounter = 1001;

    public LibraryManager() {
        addBook(new Book("101", "Clean Code", "Robert C. Martin", "Programming", 2));
        addBook(new Book("102", "Effective Java", "Joshua Bloch", "Programming", 1));
        addBook(new Book("103", "The Alchemist", "Paulo Coelho", "Fiction", 3));

        addMember(new Member("M01", "Aarav Sharma", false));
        addMember(new Member("M02", "Dr. Priya Verma", true));
    }

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public void displayAllBooks() {
        System.out.println("\n--- LIBRARY CATALOG ---");
        if (books.isEmpty()) System.out.println("No books available.");
        for (Book b : books.values()) System.out.println(b);
    }

    public void displayAllMembers() {
        System.out.println("\n--- REGISTERED MEMBERS ---");
        for (Member m : members.values()) System.out.println(m);
    }

    public void smartSearch(String keyword) {
        System.out.println("\n--- SEARCH RESULTS FOR '" + keyword + "' ---");
        String query = keyword.toLowerCase();
        boolean found = false;
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(query) ||
                    b.getAuthor().toLowerCase().contains(query) ||
                    b.getCategory().toLowerCase().contains(query) ||
                    b.getIsbn().equalsIgnoreCase(query)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books found.");
    }

    public void issueBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);

        if (member == null || book == null) {
            System.out.println("❌ Invalid Member ID or Book ISBN.");
            return;
        }
        if (!member.canBorrow()) {
            System.out.println("❌ Borrow limit reached (" + member.getMaxBorrowLimit() + " books max).");
            return;
        }
        if (member.getBorrowedIsbns().contains(isbn)) {
            System.out.println("❌ Member already has a copy of this book.");
            return;
        }

        Queue<String> queue = book.getReservationQueue();
        if (!queue.isEmpty() && !queue.peek().equals(memberId)) {
            System.out.println("⚠️ This book is currently reserved for Member ID: " + queue.peek());
            return;
        }

        if (book.issueBook()) {
            if (!queue.isEmpty() && queue.peek().equals(memberId)) {
                queue.poll();
            }
            member.getBorrowedIsbns().add(isbn);
            Transaction txn = new Transaction("TXN" + txnCounter++, memberId, isbn, 14);
            transactions.add(txn);
            System.out.println("✅ Book issued successfully! Due Date: " + txn.getDueDate());
        } else {
            System.out.println("⚠️ Book out of stock! Adding " + member.getName() + " to the smart waitlist.");
            book.addReservation(memberId);
        }
    }

    public void returnBook(String memberId, String isbn, int daysSimulated) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);

        if (member == null || book == null || !member.getBorrowedIsbns().contains(isbn)) {
            System.out.println("❌ Invalid return request. Book not issued to this member.");
            return;
        }

        for (Transaction txn : transactions) {
            if (txn.getMemberId().equals(memberId) && txn.getIsbn().equals(isbn) && !txn.isReturned()) {
                LocalDate simulatedReturnDate = LocalDate.now().plusDays(daysSimulated);
                double fine = txn.completeReturn(simulatedReturnDate);

                book.returnBook();
                member.getBorrowedIsbns().remove(isbn);

                System.out.println("✅ Book returned on " + simulatedReturnDate + ".");
                if (fine > 0) {
                    System.out.printf("💰 Overdue Fine Due: ₹%.2f (₹10/day late fee)\n", fine);
                } else {
                    System.out.println("🎉 Returned on time! No fine.");
                }

                if (!book.getReservationQueue().isEmpty()) {
                    System.out.println("🔔 ALERT: Notify Member ID '" + book.getReservationQueue().peek() + "' that '" + book.getTitle() + "' is now available!");
                }
                return;
            }
        }
    }
}

public class SmartLibrarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryManager library = new LibraryManager();

        while (true) {
            System.out.println("\n========= SMART LIBRARY SYSTEM =========");
            System.out.println("1. View All Books");
            System.out.println("2. Smart Search Book (Title/Author/Category)");
            System.out.println("3. Add New Book");
            System.out.println("4. Register Member");
            System.out.println("5. View All Members");
            System.out.println("6. Issue Book (Auto-Waitlist if Unavailable)");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice.");
                continue;
            }

            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;
                case 2:
                    System.out.print("Enter title, author, category, or ISBN: ");
                    library.smartSearch(scanner.nextLine().trim());
                    break;
                case 3:
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine().trim();
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine().trim();
                    System.out.print("Enter category: ");
                    String category = scanner.nextLine().trim();
                    System.out.print("Enter number of copies: ");
                    try {
                        int copies = Integer.parseInt(scanner.nextLine().trim());
                        library.addBook(new Book(isbn, title, author, category, copies));
                        System.out.println("Book added successfully.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number of copies.");
                    }
                    break;
                case 4:
                    System.out.print("Enter member ID: ");
                    String memberId = scanner.nextLine().trim();
                    System.out.print("Enter member name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Is the member faculty? (yes/no): ");
                    boolean isFaculty = scanner.nextLine().trim().equalsIgnoreCase("yes");
                    library.addMember(new Member(memberId, name, isFaculty));
                    System.out.println("Member registered successfully.");
                    break;
                case 5:
                    library.displayAllMembers();
                    break;
                case 6:
                    System.out.print("Enter member ID: ");
                    String issueMemberId = scanner.nextLine().trim();
                    System.out.print("Enter ISBN: ");
                    String issueIsbn = scanner.nextLine().trim();
                    library.issueBook(issueMemberId, issueIsbn);
                    break;
                case 7:
                    System.out.print("Enter member ID: ");
                    String returnMemberId = scanner.nextLine().trim();
                    System.out.print("Enter ISBN: ");
                    String returnIsbn = scanner.nextLine().trim();
                    System.out.print("Enter days since issue: ");
                    try {
                        int daysSimulated = Integer.parseInt(scanner.nextLine().trim());
                        library.returnBook(returnMemberId, returnIsbn, daysSimulated);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number of days.");
                    }
                    break;
                case 8:
                    System.out.println("Goodbye.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}