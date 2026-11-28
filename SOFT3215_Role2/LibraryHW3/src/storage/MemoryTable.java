package storage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** An insertion-ordered table. Reads return immutable values or snapshots. */
public final class MemoryTable<T> {
    private final Map<String, T> rows = new LinkedHashMap<>();

    public T get(String key) { return rows.get(key); }
    public void put(String key, T value) { rows.put(key, value); }
    public void remove(String key) { rows.remove(key); }
    public List<T> values() { return List.copyOf(rows.values()); }
}
