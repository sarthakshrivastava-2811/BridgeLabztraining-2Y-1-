/** 2. Doubly Linked List: Movie Management System. Positions are 1-based. */
public class MovieManagement {

    static class Movie {
        String title, director; int year; double rating; Movie prev, next;
        Movie(String title, String director, int year, double rating) {
            this.title = title; this.director = director; this.year = year; this.rating = rating;
        }
        @Override public String toString() {
            return String.format("%-18s | %-18s | %d | %.1f", title, director, year, rating);
        }
    }

    private Movie head, tail;
    private int size;

    public void addFirst(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        m.next = head;
        if (head != null) head.prev = m; else tail = m;
        head = m; size++;
    }

    public void addLast(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        m.prev = tail;
        if (tail != null) tail.next = m; else head = m;
        tail = m; size++;
    }

    public boolean addAt(int pos, String t, String d, int y, double r) {
        if (pos < 1 || pos > size + 1) { System.out.println("Invalid position " + pos); return false; }
        if (pos == 1) { addFirst(t, d, y, r); return true; }
        if (pos == size + 1) { addLast(t, d, y, r); return true; }
        Movie cur = head;
        for (int i = 1; i < pos; i++) cur = cur.next;         // node currently at 'pos'
        Movie m = new Movie(t, d, y, r);
        m.prev = cur.prev; m.next = cur;
        cur.prev.next = m; cur.prev = m;
        size++;
        return true;
    }

    private Movie findByTitle(String title) {
        for (Movie m = head; m != null; m = m.next) if (m.title.equalsIgnoreCase(title)) return m;
        return null;
    }

    public boolean remove(String title) {
        Movie m = findByTitle(title);
        if (m == null) return false;
        if (m.prev != null) m.prev.next = m.next; else head = m.next;
        if (m.next != null) m.next.prev = m.prev; else tail = m.prev;
        m.prev = m.next = null; size--;
        return true;
    }

    public void searchByDirector(String director) {
        boolean found = false;
        for (Movie m = head; m != null; m = m.next)
            if (m.director.equalsIgnoreCase(director)) { System.out.println(m); found = true; }
        if (!found) System.out.println("No movies by " + director);
    }

    public void searchByRating(double rating) {
        boolean found = false;
        for (Movie m = head; m != null; m = m.next)
            if (m.rating == rating) { System.out.println(m); found = true; }
        if (!found) System.out.println("No movies with rating " + rating);
    }

    public boolean updateRating(String title, double newRating) {
        Movie m = findByTitle(title);
        if (m == null) return false;
        m.rating = newRating;
        return true;
    }

    public void displayForward() {
        for (Movie m = head; m != null; m = m.next) System.out.println(m);
    }

    public void displayReverse() {
        for (Movie m = tail; m != null; m = m.prev) System.out.println(m);
    }

    public static void main(String[] args) {
        MovieManagement ml = new MovieManagement();
        ml.addLast("Inception", "Christopher Nolan", 2010, 8.8);
        ml.addFirst("Dangal", "Nitesh Tiwari", 2016, 8.3);
        ml.addLast("Interstellar", "Christopher Nolan", 2014, 8.7);
        ml.addAt(2, "3 Idiots", "Rajkumar Hirani", 2009, 8.4);

        System.out.println("Forward:"); ml.displayForward();
        System.out.println("\nReverse:"); ml.displayReverse();

        System.out.println("\nSearch director = Christopher Nolan:"); ml.searchByDirector("Christopher Nolan");
        System.out.println("\nSearch rating = 8.3:"); ml.searchByRating(8.3);

        ml.updateRating("Inception", 9.0);
        ml.remove("3 Idiots");
        System.out.println("\nAfter updating Inception rating and removing 3 Idiots:"); ml.displayForward();
    }
}
