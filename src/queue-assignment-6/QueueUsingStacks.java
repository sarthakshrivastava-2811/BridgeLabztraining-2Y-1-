import java.util.Stack;

/** Queue using two stacks. Enqueue O(1); dequeue amortized O(1). */
public class QueueUsingStacks<T> {
    private final Stack<T> in = new Stack<>();   // receives enqueued items
    private final Stack<T> out = new Stack<>();  // serves dequeued items

    public void enqueue(T x) { in.push(x); }

    public T dequeue() {
        shift();
        if (out.isEmpty()) throw new RuntimeException("Queue underflow");
        return out.pop();
    }

    public T peek() {
        shift();
        if (out.isEmpty()) throw new RuntimeException("Queue is empty");
        return out.peek();
    }

    public boolean isEmpty() { return in.isEmpty() && out.isEmpty(); }

    // Transfer only when 'out' is empty -> preserves FIFO order
    private void shift() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
    }

    public static void main(String[] args) {
        QueueUsingStacks<Integer> q = new QueueUsingStacks<>();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println(q.dequeue()); // 1
        q.enqueue(4);
        System.out.println(q.dequeue()); // 2
        System.out.println(q.dequeue()); // 3
        System.out.println(q.dequeue()); // 4
    }
}
