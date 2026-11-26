package Queue;

public interface Queue<E> {
    boolean add(E element);

    boolean offer(E element);

    E remove();

    E poll();

    E element();

    E peek();

    boolean isEmpty();

    int size();
}
