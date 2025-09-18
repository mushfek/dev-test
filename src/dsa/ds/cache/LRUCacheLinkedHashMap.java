package dsa.ds.cache;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class LRUCacheLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    public LRUCacheLinkedHashMap(int capacity) {
        super(capacity, 0.75f, true);

        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}
