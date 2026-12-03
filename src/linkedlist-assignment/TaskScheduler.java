/** 3. Circular Linked List: Task Scheduler. Uses a tail pointer (head = tail.next). Positions are 1-based. */
public class TaskScheduler {

    static class Task {
        int id; String name; int priority; String dueDate; Task next;
        Task(int id, String name, int priority, String dueDate) {
            this.id = id; this.name = name; this.priority = priority; this.dueDate = dueDate;
        }
        @Override public String toString() {
            return String.format("Task #%d | %-14s | priority %d | due %s", id, name, priority, dueDate);
        }
    }

    private Task tail, current;
    private int size;

    public void addFirst(int id, String name, int priority, String due) {
        Task t = new Task(id, name, priority, due);
        if (tail == null) { tail = t; t.next = t; current = t; }
        else { t.next = tail.next; tail.next = t; }
        size++;
    }

    public void addLast(int id, String name, int priority, String due) {
        Task t = new Task(id, name, priority, due);
        if (tail == null) { t.next = t; tail = t; current = t; }
        else { t.next = tail.next; tail.next = t; tail = t; }   // new node becomes the tail
        size++;
    }

    public boolean addAt(int pos, int id, String name, int priority, String due) {
        if (pos < 1 || pos > size + 1) { System.out.println("Invalid position " + pos); return false; }
        if (pos == 1) { addFirst(id, name, priority, due); return true; }
        if (pos == size + 1) { addLast(id, name, priority, due); return true; }
        Task prev = tail.next;
        for (int i = 1; i < pos - 1; i++) prev = prev.next;
        Task t = new Task(id, name, priority, due);
        t.next = prev.next; prev.next = t; size++;
        return true;
    }

    public boolean remove(int id) {
        if (tail == null) { System.out.println("No tasks."); return false; }
        Task prev = tail, cur = tail.next;
        for (int i = 0; i < size; i++) {                 // at most one full cycle
            if (cur.id == id) {
                if (size == 1) { tail = null; current = null; }
                else {
                    prev.next = cur.next;
                    if (cur == tail) tail = prev;
                    if (cur == current) current = cur.next;
                }
                size--;
                return true;
            }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    public void viewCurrent() {
        System.out.println(current == null ? "No tasks." : "Current -> " + current);
    }

    public void moveNext() {
        if (current != null) current = current.next;
    }

    public void display() {
        if (tail == null) { System.out.println("(no tasks)"); return; }
        Task t = tail.next;
        do { System.out.println(t); t = t.next; } while (t != tail.next);   // stop after one cycle
    }

    public void searchByPriority(int priority) {
        if (tail == null) { System.out.println("(no tasks)"); return; }
        boolean found = false;
        Task t = tail.next;
        do {
            if (t.priority == priority) { System.out.println(t); found = true; }
            t = t.next;
        } while (t != tail.next);
        if (!found) System.out.println("No task with priority " + priority);
    }

    public static void main(String[] args) {
        TaskScheduler ts = new TaskScheduler();
        ts.addLast(1, "Write report", 2, "2026-12-10");
        ts.addLast(2, "Fix bug", 1, "2026-12-06");
        ts.addFirst(3, "Team meeting", 3, "2026-12-05");
        ts.addAt(2, 4, "Code review", 1, "2026-12-07");

        System.out.println("All tasks from head:"); ts.display();

        System.out.println("\nCycling through tasks:");
        for (int i = 0; i < 6; i++) { ts.viewCurrent(); ts.moveNext(); }   // wraps around

        System.out.println("\nSearch priority 1:"); ts.searchByPriority(1);

        ts.remove(2);
        ts.remove(3);
        System.out.println("\nAfter removing tasks 2 and 3:"); ts.display();
    }
}
