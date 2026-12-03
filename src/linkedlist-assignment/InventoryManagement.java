import java.util.Comparator;

/** 4. Singly Linked List: Inventory Management System (with merge sort). Positions are 1-based. */
public class InventoryManagement {

    static class Item {
        String name; int id; int quantity; double price; Item next;
        Item(String name, int id, int quantity, double price) {
            this.name = name; this.id = id; this.quantity = quantity; this.price = price;
        }
        @Override public String toString() {
            return String.format("ID: %-4d %-10s Qty: %-4d Price: %8.2f", id, name, quantity, price);
        }
    }

    private Item head;
    private int size;

    public boolean addFirst(String name, int id, int qty, double price) {
        if (findById(id) != null) { System.out.println("Item ID " + id + " already exists."); return false; }
        Item it = new Item(name, id, qty, price);
        it.next = head; head = it; size++;
        return true;
    }

    public boolean addLast(String name, int id, int qty, double price) {
        if (findById(id) != null) { System.out.println("Item ID " + id + " already exists."); return false; }
        Item it = new Item(name, id, qty, price);
        if (head == null) head = it;
        else { Item t = head; while (t.next != null) t = t.next; t.next = it; }
        size++;
        return true;
    }

    public boolean addAt(int pos, String name, int id, int qty, double price) {
        if (pos < 1 || pos > size + 1) { System.out.println("Invalid position " + pos); return false; }
        if (pos == 1) return addFirst(name, id, qty, price);
        if (findById(id) != null) { System.out.println("Item ID " + id + " already exists."); return false; }
        Item prev = head;
        for (int i = 1; i < pos - 1; i++) prev = prev.next;
        Item it = new Item(name, id, qty, price);
        it.next = prev.next; prev.next = it; size++;
        return true;
    }

    public boolean remove(int id) {
        if (head == null) return false;
        if (head.id == id) { head = head.next; size--; return true; }
        Item prev = head;
        while (prev.next != null && prev.next.id != id) prev = prev.next;
        if (prev.next == null) return false;
        prev.next = prev.next.next; size--;
        return true;
    }

    public boolean updateQuantity(int id, int newQty) {
        Item it = findById(id);
        if (it == null) return false;
        it.quantity = newQty;
        return true;
    }

    public Item findById(int id) {
        for (Item t = head; t != null; t = t.next) if (t.id == id) return t;
        return null;
    }

    public Item findByName(String name) {
        for (Item t = head; t != null; t = t.next) if (t.name.equalsIgnoreCase(name)) return t;
        return null;
    }

    public double totalValue() {
        double total = 0;
        for (Item t = head; t != null; t = t.next) total += t.price * t.quantity;
        return total;
    }

    /** field: "name" or "price". */
    public void sort(String field, boolean ascending) {
        Comparator<Item> cmp = field.equalsIgnoreCase("price")
                ? Comparator.comparingDouble((Item i) -> i.price)
                : (a, b) -> a.name.compareToIgnoreCase(b.name);
        if (!ascending) cmp = cmp.reversed();
        head = mergeSort(head, cmp);
    }

    private Item mergeSort(Item h, Comparator<Item> cmp) {
        if (h == null || h.next == null) return h;
        Item slow = h, fast = h.next;                  // find middle
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Item right = slow.next;
        slow.next = null;                              // split
        return merge(mergeSort(h, cmp), mergeSort(right, cmp), cmp);
    }

    private Item merge(Item a, Item b, Comparator<Item> cmp) {
        Item dummy = new Item("", 0, 0, 0), t = dummy;
        while (a != null && b != null) {
            if (cmp.compare(a, b) <= 0) { t.next = a; a = a.next; }
            else { t.next = b; b = b.next; }
            t = t.next;
        }
        t.next = (a != null) ? a : b;
        return dummy.next;
    }

    public void display() {
        if (head == null) { System.out.println("(inventory empty)"); return; }
        for (Item t = head; t != null; t = t.next) System.out.println(t);
    }

    public static void main(String[] args) {
        InventoryManagement inv = new InventoryManagement();
        inv.addLast("Keyboard", 101, 10, 799.50);
        inv.addLast("Mouse", 102, 25, 349.00);
        inv.addFirst("Monitor", 103, 5, 8999.99);
        inv.addAt(2, "Cable", 104, 50, 99.00);

        System.out.println("Inventory:"); inv.display();
        System.out.printf("Total value: %.2f%n", inv.totalValue());

        inv.updateQuantity(102, 30);
        System.out.println("\nSearch ID 102: " + inv.findById(102));
        System.out.println("Search name 'monitor': " + inv.findByName("monitor"));

        inv.sort("name", true);  System.out.println("\nSorted by name (asc):");  inv.display();
        inv.sort("price", false); System.out.println("\nSorted by price (desc):"); inv.display();

        inv.remove(104);
        System.out.println("\nAfter removing ID 104:"); inv.display();
        System.out.printf("Total value: %.2f%n", inv.totalValue());
    }
}
