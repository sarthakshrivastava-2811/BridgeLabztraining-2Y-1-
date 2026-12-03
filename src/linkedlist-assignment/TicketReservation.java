import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** 9. Circular Linked List: Online Ticket Reservation System (tail pointer; head = tail.next). */
public class TicketReservation {

    static class Ticket {
        int id; String customer, movie; int seat; String bookingTime; Ticket next;
        Ticket(int id, String customer, String movie, int seat, String bookingTime) {
            this.id = id; this.customer = customer; this.movie = movie; this.seat = seat; this.bookingTime = bookingTime;
        }
        @Override public String toString() {
            return String.format("Ticket #%d | %-8s | %-14s | Seat %-3d | %s", id, customer, movie, seat, bookingTime);
        }
    }

    private Ticket tail;
    private int size;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /** Add at the end; booking time is the current time. */
    public boolean addTicket(int id, String customer, String movie, int seat) {
        if (exists(id)) { System.out.println("Ticket ID " + id + " already exists."); return false; }
        Ticket t = new Ticket(id, customer, movie, seat, LocalDateTime.now().format(FMT));
        if (tail == null) { t.next = t; tail = t; }
        else { t.next = tail.next; tail.next = t; tail = t; }
        size++;
        return true;
    }

    private boolean exists(int id) {
        if (tail == null) return false;
        Ticket t = tail.next;
        do { if (t.id == id) return true; t = t.next; } while (t != tail.next);
        return false;
    }

    public boolean removeTicket(int id) {
        if (tail == null) { System.out.println("No tickets booked."); return false; }
        Ticket prev = tail, cur = tail.next;
        for (int i = 0; i < size; i++) {            // one full cycle at most
            if (cur.id == id) {
                if (size == 1) tail = null;
                else { prev.next = cur.next; if (cur == tail) tail = prev; }
                size--;
                return true;
            }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    public void display() {
        if (tail == null) { System.out.println("(no tickets)"); return; }
        Ticket t = tail.next;
        do { System.out.println(t); t = t.next; } while (t != tail.next);
    }

    public void searchByCustomer(String name) { search(name, true); }
    public void searchByMovie(String movie)   { search(movie, false); }

    private void search(String key, boolean byCustomer) {
        if (tail == null) { System.out.println("(no tickets)"); return; }
        boolean found = false;
        Ticket t = tail.next;
        do {
            String field = byCustomer ? t.customer : t.movie;
            if (field.equalsIgnoreCase(key)) { System.out.println(t); found = true; }
            t = t.next;
        } while (t != tail.next);
        if (!found) System.out.println("No tickets found for '" + key + "'");
    }

    public int totalTickets() { return size; }

    public static void main(String[] args) {
        TicketReservation tr = new TicketReservation();
        tr.addTicket(101, "Aman", "Inception", 12);
        tr.addTicket(102, "Riya", "Dangal", 5);
        tr.addTicket(103, "Aman", "Dangal", 6);
        tr.addTicket(104, "Karan", "Interstellar", 20);

        System.out.println("All tickets:"); tr.display();
        System.out.println("\nTotal booked: " + tr.totalTickets());

        System.out.println("\nSearch customer 'Aman':"); tr.searchByCustomer("Aman");
        System.out.println("\nSearch movie 'Dangal':"); tr.searchByMovie("Dangal");

        tr.removeTicket(102);
        tr.removeTicket(104);
        System.out.println("\nAfter cancelling 102 and 104:"); tr.display();
        System.out.println("Total booked: " + tr.totalTickets());
    }
}
