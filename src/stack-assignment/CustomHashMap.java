import java.util.LinkedList;

/** Basic generic HashMap with separate chaining and automatic resizing. */
public class CustomHashMap<K, V> {

    private static class Node<K, V> {
        final K key; V value;
        Node(K k, V v) { key = k; value = v; }
    }

    private LinkedList<Node<K, V>>[] buckets;
    private int size;
    private static final double LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public CustomHashMap() { buckets = new LinkedList[16]; }

    private int index(K key, int length) {
        return key == null ? 0 : (key.hashCode() & 0x7fffffff) % length;
    }

    public void put(K key, V value) {
        int i = index(key, buckets.length);
        if (buckets[i] == null) buckets[i] = new LinkedList<>();
        for (Node<K, V> n : buckets[i])
            if (equal(n.key, key)) { n.value = value; return; }   // update
        buckets[i].add(new Node<>(key, value));
        if (++size > buckets.length * LOAD_FACTOR) resize();
    }

    public V get(K key) {
        int i = index(key, buckets.length);
        if (buckets[i] != null)
            for (Node<K, V> n : buckets[i]) if (equal(n.key, key)) return n.value;
        return null;
    }

    public boolean containsKey(K key) { return get(key) != null; }

    public V remove(K key) {
        int i = index(key, buckets.length);
        if (buckets[i] == null) return null;
        for (Node<K, V> n : buckets[i]) {
            if (equal(n.key, key)) { buckets[i].remove(n); size--; return n.value; }
        }
        return null;
    }

    public int size() { return size; }

    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Node<K, V>>[] old = buckets;
        buckets = new LinkedList[old.length * 2];
        for (LinkedList<Node<K, V>> b : old) {
            if (b == null) continue;
            for (Node<K, V> n : b) {
                int i = index(n.key, buckets.length);
                if (buckets[i] == null) buckets[i] = new LinkedList<>();
                buckets[i].add(n);
            }
        }
    }

    private boolean equal(K a, K b) { return a == null ? b == null : a.equals(b); }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("apple", 1); map.put("banana", 2); map.put("apple", 10);
        System.out.println(map.get("apple"));    // 10
        System.out.println(map.get("banana"));   // 2
        System.out.println(map.remove("banana")); // 2
        System.out.println(map.get("banana"));   // null
        for (int i = 0; i < 100; i++) map.put("k" + i, i);   // triggers resize
        System.out.println(map.size() + " " + map.get("k57")); // 101 57
    }
}
