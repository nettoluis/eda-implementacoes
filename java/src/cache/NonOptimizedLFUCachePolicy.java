import java.util.*;

public class NonOptimizedLFUCachePolicy implements CachePolicy {
    private int capacity;
    private DoublyLinkedList cache;
    
    public NonOptimizedLFUCachePolicy(int capacity) {
        this.capacity = capacity;
        this.cache = new DoublyLinkedList();
    }
    
    // O(1)
    private void updateFreq(Node node) {
        node.freq++;
    }


    // O(n)
    public String get(int key) {
        Node aux = search(key);

        if (aux == this.cache.tail) return null;
        else updateFreq(aux);

        return aux.value;
    }
    
    // O(n)
    public void put(int key, String value) {
        Node aux = search(key);

        // key já está em cache
        if (aux != this.cache.tail) {
            aux.value = value;
            updateFreq(aux);
            return;
        }

        // key não existe e cache cheio
        if (this.isFull()) {
            Node lfu = findLFU();
            this.cache.remove(lfu);
        }

        Node newNode = new Node(key, value);
        this.cache.add(newNode);
    }

    // O(n)
    private Node search(int key) {
        Node aux = this.cache.head.next;

        while (aux != this.cache.tail && aux.key != key) {
            aux = aux.next;
        }

        return aux;
    }

    // O(n)
    private Node findLFU() {
        Node lfu = null;
        Node aux = this.cache.tail.prev;
        while (aux != this.cache.head) {
            if (lfu == null || aux.freq < lfu.freq) {
                lfu = aux;
            }
            aux = aux.prev;
        }

        return lfu;
    }

    public int size() {
        return this.cache.size;
    }

    public boolean isFull() {
        return this.size() == this.capacity;
    }
}
