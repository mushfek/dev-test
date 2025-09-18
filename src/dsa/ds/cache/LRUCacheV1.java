package dsa.ds.cache;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class LRUCacheV1<K, V> {

    private final Map<K, V> map;
    private final LinkedList<K> list;

    private final int capacity;
    private int counter;

    public LRUCacheV1(int capacity) {
        this.map = new HashMap<>(capacity);
        this.list = new LinkedList<>();

        this.capacity = capacity;
        this.counter = 0;
    }

    public V get(K key) {
        return this.map.get(key);
    }

    public void put(K key, V value) {
        if (this.counter >= this.capacity) {
            K lastKey = this.list.getLast();

            this.map.remove(lastKey);
            this.list.removeLast();
            this.counter--;
        }

        this.map.put(key, value);
        this.list.addFirst(key);

        this.counter++;
    }

    public V remove(K key) {
        V value = this.map.get(key);
        if (value == null) {
            return null;
        }

        this.map.remove(key);
        this.list.remove(key);

        this.counter--;

        return value;
    }

    public Set<Map.Entry<K, V>> getAll() {
        return this.map.entrySet();
    }
}
