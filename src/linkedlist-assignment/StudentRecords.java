/** 1. Singly Linked List: Student Record Management. Positions are 1-based. */
public class StudentRecords {

    static class Student {
        int roll; String name; int age; String grade; Student next;
        Student(int roll, String name, int age, String grade) {
            this.roll = roll; this.name = name; this.age = age; this.grade = grade;
        }
        @Override public String toString() {
            return String.format("Roll: %-4d Name: %-10s Age: %-3d Grade: %s", roll, name, age, grade);
        }
    }

    private Student head;
    private int size;

    private boolean duplicate(int roll) {
        if (search(roll) != null) { System.out.println("Roll " + roll + " already exists."); return true; }
        return false;
    }

    public boolean addFirst(int roll, String name, int age, String grade) {
        if (duplicate(roll)) return false;
        Student s = new Student(roll, name, age, grade);
        s.next = head; head = s; size++;
        return true;
    }

    public boolean addLast(int roll, String name, int age, String grade) {
        if (duplicate(roll)) return false;
        Student s = new Student(roll, name, age, grade);
        if (head == null) head = s;
        else { Student t = head; while (t.next != null) t = t.next; t.next = s; }
        size++;
        return true;
    }

    public boolean addAt(int pos, int roll, String name, int age, String grade) {
        if (pos < 1 || pos > size + 1) { System.out.println("Invalid position " + pos); return false; }
        if (pos == 1) return addFirst(roll, name, age, grade);
        if (duplicate(roll)) return false;
        Student prev = head;
        for (int i = 1; i < pos - 1; i++) prev = prev.next;   // node just before the position
        Student s = new Student(roll, name, age, grade);
        s.next = prev.next; prev.next = s; size++;
        return true;
    }

    public boolean delete(int roll) {
        if (head == null) { System.out.println("List is empty."); return false; }
        if (head.roll == roll) { head = head.next; size--; return true; }
        Student prev = head;
        while (prev.next != null && prev.next.roll != roll) prev = prev.next;
        if (prev.next == null) return false;
        prev.next = prev.next.next; size--;
        return true;
    }

    public Student search(int roll) {
        for (Student t = head; t != null; t = t.next) if (t.roll == roll) return t;
        return null;
    }

    public boolean updateGrade(int roll, String newGrade) {
        Student s = search(roll);
        if (s == null) return false;
        s.grade = newGrade;
        return true;
    }

    public void display() {
        if (head == null) { System.out.println("(no records)"); return; }
        for (Student t = head; t != null; t = t.next) System.out.println(t);
    }

    public static void main(String[] args) {
        StudentRecords list = new StudentRecords();
        list.addLast(2, "Riya", 19, "A");
        list.addFirst(1, "Aman", 20, "B");
        list.addLast(4, "Neha", 19, "A");
        list.addAt(3, 3, "Karan", 21, "C");
        System.out.println("All students:"); list.display();

        System.out.println("\nSearch roll 3: " + list.search(3));
        System.out.println("Search roll 9: " + list.search(9));

        list.updateGrade(3, "A+");
        System.out.println("\nAfter updating grade of roll 3:"); list.display();

        list.delete(1);
        list.delete(4);
        System.out.println("\nAfter deleting rolls 1 and 4:"); list.display();
    }
}
