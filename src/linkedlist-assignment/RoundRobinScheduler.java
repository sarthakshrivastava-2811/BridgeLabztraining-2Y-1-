import java.util.ArrayList;
import java.util.List;

/**
 * 6. Circular Linked List: Round Robin Scheduling.
 * All processes are assumed to arrive at time 0, so waiting = turnaround - burst.
 * (Priority is stored per the problem statement but round robin itself ignores it.)
 */
public class RoundRobinScheduler {

    static class Process {
        int id, burst, remaining, priority, completion; Process next;
        Process(int id, int burst, int priority) {
            this.id = id; this.burst = burst; this.remaining = burst; this.priority = priority;
        }
    }

    private Process tail;                                   // head = tail.next
    private int size;
    private final List<Process> finished = new ArrayList<>();

    /** Add at the end of the circular list. */
    public void addProcess(int id, int burst, int priority) {
        Process p = new Process(id, burst, priority);
        if (tail == null) { p.next = p; tail = p; }
        else { p.next = tail.next; tail.next = p; tail = p; }
        size++;
    }

    /** Remove by Process ID. */
    public boolean removeProcess(int id) {
        if (tail == null) return false;
        Process prev = tail, cur = tail.next;
        for (int i = 0; i < size; i++) {
            if (cur.id == id) { unlink(prev, cur); return true; }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    private void unlink(Process prev, Process p) {
        if (size == 1) tail = null;
        else { prev.next = p.next; if (p == tail) tail = prev; }
        size--;
    }

    public void display() {
        if (tail == null) { System.out.println("Queue: (empty)"); return; }
        StringBuilder sb = new StringBuilder("Queue: ");
        Process p = tail.next;
        do { sb.append("P").append(p.id).append("(rem=").append(p.remaining).append(") -> "); p = p.next; }
        while (p != tail.next);
        System.out.println(sb.append("(back to P").append(tail.next.id).append(")"));
    }

    public void simulate(int quantum) {
        int time = 0, round = 0;
        while (tail != null) {
            System.out.println("--- Round " + (++round) + " ---");
            int count = size;                               // processes present at the start of the round
            Process prev = tail, cur = tail.next;
            for (int i = 0; i < count; i++) {
                int run = Math.min(quantum, cur.remaining);
                System.out.printf("  t=%2d-%2d : P%d runs for %d%n", time, time + run, cur.id, run);
                time += run;
                cur.remaining -= run;
                if (cur.remaining == 0) {
                    cur.completion = time;
                    System.out.println("            P" + cur.id + " finished at t=" + time);
                    Process done = cur;
                    cur = cur.next;                          // advance before unlinking
                    unlink(prev, done);
                    finished.add(done);
                } else {
                    prev = cur; cur = cur.next;
                }
            }
            display();                                       // state of the circular queue after the round
        }
    }

    public void printStats() {
        System.out.println("\nPID  Burst  Completion(TAT)  Waiting");
        double totalWait = 0, totalTat = 0;
        for (Process p : finished) {
            int tat = p.completion, wait = tat - p.burst;   // arrival time = 0
            totalWait += wait; totalTat += tat;
            System.out.printf("P%-3d %-6d %-16d %d%n", p.id, p.burst, tat, wait);
        }
        System.out.printf("Average waiting time    : %.2f%n", totalWait / finished.size());
        System.out.printf("Average turnaround time : %.2f%n", totalTat / finished.size());
    }

    public static void main(String[] args) {
        RoundRobinScheduler rr = new RoundRobinScheduler();
        rr.addProcess(1, 10, 2);
        rr.addProcess(2, 5, 1);
        rr.addProcess(3, 8, 3);
        System.out.println("Initial:"); rr.display();
        System.out.println("\nTime quantum = 3\n");
        rr.simulate(3);
        rr.printStats();
    }
}
