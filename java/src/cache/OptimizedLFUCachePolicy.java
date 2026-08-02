import java.util.*;

class Node {
    int key;
    String value;
    int freq;
    Node prev;
    Node next;
    
    public Node(int key, String value) {
        this.key = key;
        this.value = value;
        this.freq = 1;
    }
}

class DoublyLinkedList {
    Node head;
    Node tail;
    int size;
    
    public DoublyLinkedList() {
        head = new Node(0, "head");
        tail = new Node(0, "tail");
        head.next = tail;
        tail.prev = head;
        size = 0;
    }
    
    public void add(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
        size++;
    }
    
    public void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
    }
    
    public Node removeLast() {
        if (size > 0) {
            Node last = tail.prev;
            remove(last);
            return last;
        }
        return null;
    }
}

public class OptimizedLFUCachePolicy implements CachePolicy {
    private int capacity;
    private int minFreq;
    private Map<Integer, Node> keyToNode;
    private Map<Integer, DoublyLinkedList> freqToList;
    
    public OptimizedLFUCachePolicy(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        this.keyToNode = new HashMap<>();
        this.freqToList = new HashMap<>();
    }
    
    // tem que ser O(1)
    private void updateFreq(Node node) {
        DoublyLinkedList oldList = freqToList.get(node.freq);
        oldList.remove(node);

        if (oldList.size == 0 && node.freq == minFreq) minFreq++;

        node.freq++;
        getOrCreateList(node.freq).add(node);
    }

    private DoublyLinkedList getOrCreateList(int freq) {
        DoublyLinkedList list = freqToList.get(freq);
        if (list == null) {
            list = new DoublyLinkedList();
            freqToList.put(freq, list);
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
            DoublyLinkedList list = freqToList.get(minFreq);
            Node evicted = list.removeLast();

            if (evicted != null) keyToNode.remove(evicted.key);
        }

        node = new Node(key, value);
        keyToNode.put(key, node);
        getOrCreateList(1).add(node);
        minFreq = 1;
    }

    public int size() {
        return this.keyToNode.size();
    }

    public boolean isFull() {
        return this.size() == this.capacity;
    }
}
