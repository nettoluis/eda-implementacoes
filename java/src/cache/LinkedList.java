public class LinkedList {
    Node head;
    Node tail;
    int size;
    
    public LinkedList() {
        head = null;
        tail = null; 
        size = 0;
    }

    public void addFirst(String value) {
        Node newNode = new Node(value);

        if (this.isEmpty()) {
            this.head = newNode;
            this.tail = newNode;
        } else {
            newNode.next = this.head;
            this.head.prev = newNode;
            this.head = newNode;
        }

        size++;
    }

    public void addFirst(Node node) {
        if (this.isEmpty()) {
            this.head = node;
            this.tail = node;
        } else {
            node.next = this.head;
            this.head.prev = node;
            this.head = node;
        }

        size++;
    }
    
    public Node getNode(String value) {
        Node aux = this.head;
        while (aux != null) {
            if (aux.value.equals(value))
                return aux;
            aux = aux.next;
        }

        return null;
    }

    public Node removeLFU() {
        Node aux = this.head;

        while (aux.next != null && aux.frequency >= aux.next.frequency) {
            aux = aux.next;
        }

        remove(aux);
        return aux;

    }

    public Node getLFU() {
        Node aux = this.head;

        while (aux.next != null && aux.frequency >= aux.next.frequency) {
            aux = aux.next;
        }

        return aux;

    }

    public Node remove(Node node) {
        if (isEmpty()) throw new IndexOutOfBoundsException();

        if (node == this.head) {
            return removeFirst();
        } else if (node == this.tail) {
            return removeLast();
        }

        node.prev.next = node.next;
        node.next.prev = node.prev;
        size -= 1;
        return node;
    }

    public Node removeFirst() {
        if (isEmpty()) throw new IndexOutOfBoundsException();
        
        Node first = this.head;
        
        if (first.next == null) {
            this.head = null;
            this.tail = null;
        } else {
            this.head = this.head.next;
            this.head.prev = null;
        }
        
        size -= 1;
        return first;
    }

    public Node removeLast() {
        if (isEmpty()) throw new IndexOutOfBoundsException();
        
        Node last = this.tail;
        
        if (last.prev == null) {
            this.head = null;
            this.tail = null;
        } else {
            this.tail = this.tail.prev;
            this.tail.next = null;
        }
        
        size -= 1;
        return last;
    }

    public void sortByFrequency(Node node) {
        Node aux = node.next;

        while (aux != null && node.frequency > aux.frequency) {
            node.next = aux.next;
            aux.prev = node.prev;

            aux.next = node;
            node.prev = aux;

            if (node == this.head && aux == this.tail) {
                this.head = aux;
                this.tail = node;

            } else if (node == this.head) {
                node.next.prev = node;
                this.head = aux;

            } else if (aux == this.tail) {
                aux.prev.next = aux;
                this.tail = node;

            } else {
                node.next.prev = node;
                aux.prev.next = aux;
            }

            aux = aux.next;
        }
    }

    public boolean isEmpty() {
        return this.head == null && this.tail == null;
    }
    
    public String toString() {
        if (isEmpty()) return "";

        Node aux = this.head;
        String out = "";
        while (aux != null) {
            out += aux.value + ", ";
            aux = aux.next;
        }
        return out.substring(0, out.length() - 2);
    }
}

class Node {
    int key;
    String value;
    int frequency;
    Node prev;
    Node next;
    
    public Node(int key, String value) {
        this.key = key;
        this.value = value;
        this.frequency = 1;
    }

    //for non-optmized version
    public Node(String value) {
        this.key = -1;
        this.value = value;
        this.frequency = 1;
    }
}
