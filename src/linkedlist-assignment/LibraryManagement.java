/** 5. Doubly Linked List: Library Management System. Positions are 1-based. */
public class LibraryManagement {

    static class Book {
        String title, author, genre; int id; boolean available; Book prev, next;
        Book(String title, String author, String genre, int id, boolean available) {
            this.title = title; this.author = author; this.genre = genre; this.id = id; this.available = available;
        }
        @Override public String toString() {
            return String.format("ID: %-4d %-22s %-18s %-10s %s", id, title, author, genre,
                    available ? "Available" : "Issued");
        }
    }

    private Book head, tail;
    private int size;

    public void addFirst(String t, String a, String g, int id, boolean av) {
        Book b = new Book(t, a, g, id, av);
        b.next = head;
        if (head != null) head.prev = b; else tail = b;
        head = b; size++;
    }

    public void addLast(String t, String a, String g, int id, boolean av) {
        Book b = new Book(t, a, g, id, av);
        b.prev = tail;
        if (tail != null) tail.next = b; else head = b;
        tail = b; size++;
    }

    public boolean addAt(int pos, String t, String a, String g, int id, boolean av) {
        if (pos < 1 || pos > size + 1) { System.out.println("Invalid position " + pos); return false; }
        if (pos == 1) { addFirst(t, a, g, id, av); return true; }
        if (pos == size + 1) { addLast(t, a, g, id, av); return true; }
        Book cur = head;
        for (int i = 1; i < pos; i++) cur = cur.next;
        Book b = new Book(t, a, g, id, av);
        b.prev = cur.prev; b.next = cur;
        cur.prev.next = b; cur.prev = b;
        size++;
        return true;
    }

    private Book findById(int id) {
        for (Book b = head; b != null; b = b.next) if (b.id == id) return b;
        return null;
    }

    public boolean remove(int id) {
        Book b = findById(id);
        if (b == null) return false;
        if (b.prev != null) b.prev.next = b.next; else head = b.next;
        if (b.next != null) b.next.prev = b.prev; else tail = b.prev;
        b.prev = b.next = null; size--;
        return true;
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b = head; b != null; b = b.next)
            if (b.title.equalsIgnoreCase(title)) { System.out.println(b); found = true; }
        if (!found) System.out.println("No book titled '" + title + "'");
    }

    public void searchByAuthor(String author) {
        boolean found = false;
        for (Book b = head; b != null; b = b.next)
            if (b.author.equalsIgnoreCase(author)) { System.out.println(b); found = true; }
        if (!found) System.out.println("No books by " + author);
    }

    public boolean updateAvailability(int id, boolean available) {
        Book b = findById(id);
        if (b == null) return false;
        b.available = available;
        return true;
    }

    public void displayForward() { for (Book b = head; b != null; b = b.next) System.out.println(b); }
    public void displayReverse() { for (Book b = tail; b != null; b = b.prev) System.out.println(b); }
    public int count() { return size; }

    public static void main(String[] args) {
        LibraryManagement lib = new LibraryManagement();
        lib.addLast("Clean Code", "Robert Martin", "Tech", 1, true);
        lib.addLast("The Alchemist", "Paulo Coelho", "Fiction", 2, true);
        lib.addFirst("Wings of Fire", "APJ Abdul Kalam", "Biography", 3, true);
        lib.addAt(2, "Refactoring", "Robert Martin", "Tech", 4, false);

        System.out.println("Forward:"); lib.displayForward();
        System.out.println("\nReverse:"); lib.displayReverse();
        System.out.println("\nTotal books: " + lib.count());

        System.out.println("\nSearch by author 'Robert Martin':"); lib.searchByAuthor("Robert Martin");
        System.out.println("Search by title 'The Alchemist':"); lib.searchByTitle("The Alchemist");

        lib.updateAvailability(4, true);
        lib.updateAvailability(2, false);
        lib.remove(3);
        System.out.println("\nAfter updating availability and removing ID 3:"); lib.displayForward();
        System.out.println("Total books: " + lib.count());
    }
}
