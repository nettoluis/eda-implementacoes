import java.util.*;

public class OptimizedLFUCachePolicy implements CachePolicy {
    private int capacity;
    private int minFreq;
    private Map<Integer, Node> keyToNode;
    private Map<Integer, LinkedList> freqToList;
    
    public OptimizedLFUCachePolicy(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        this.keyToNode = new HashMap<>();
        this.freqToList = new HashMap<>();
    }
    
    // tem que ser O(1)
    private void updateFreq(Node node) {
        LinkedList oldList = freqToList.get(node.frequency);
        oldList.remove(node);

        if (oldList.size == 0 && node.frequency == minFreq) minFreq++;

        node.frequency++;
        getOrCreateList(node.frequency).addFirst(node);
    }

    private LinkedList getOrCreateList(int frequency) {
        LinkedList list = freqToList.get(frequency);
        if (list == null) {
            list = new LinkedList();
            freqToList.put(frequency, list);
        }
        return list;
    }

    // tem que ser O(1)
    public String get(int key) {
        Node node = keyToNode.get(key);

        if (node == null) return null;

        updateFreq(node);

        return node.value;
    }
    
    // tem que ser O(1)
    public void put(int key, String value) {
        // primeiro caso: chave já existe
        Node node = keyToNode.get(key);

        if (node != null) {
            node.value = value;
            updateFreq(node);
            return;
        }

        // segundo caso: chave não existe ainda

        // verificação caso o cache esteja cheio
        if (keyToNode.size() >= capacity) {
            LinkedList list = freqToList.get(minFreq);
            Node evicted = list.removeLast();

            if (evicted != null) keyToNode.remove(evicted.key);
        }

        node = new Node(key, value);
        keyToNode.put(key, node);
        getOrCreateList(1).addFirst(node);
        minFreq = 1;
    }

    public int size() {
        return this.keyToNode.size();
    }

    public boolean isFull() {
        return this.size() == this.capacity;
    }
}
