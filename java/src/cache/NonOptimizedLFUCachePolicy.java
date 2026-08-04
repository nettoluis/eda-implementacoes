
public class NonOptimizedLFUCachePolicy {
    private int capacity;
    private LinkedList cache;
    
    public NonOptimizedLFUCachePolicy(int capacity) {
        this.capacity = capacity;
        this.cache = new LinkedList();
    }
    
    // O(1)
    private void updateFrequency(Node node) {
        node.frequency++;
    }

    public String get(String value) {
        Node toSearch = cache.getNode(value);

        if (toSearch != null) {
            updateFrequency(toSearch);
            cache.sortByFrequency(toSearch);
            return toSearch.value;

        } else if (this.isFull()) {
            cache.removeLFU();
        }

        cache.addFirst(value);
        return null;
    }

    public String getLFU() {
        return this.cache.getLFU().value;
    }

    public int size() {
        return this.cache.size;
    }

    public boolean isFull() {
        return this.size() == this.capacity;
    }

    public String toString() {
        return this.cache.toString();
    }
}
