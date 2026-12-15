public class Node {
    int key;
    int value;
    Node prev;
    Node next;

    Node(int key, int value){
        this.key = key;
        this.value = value;
        this.next = null;
        this.prev = null;
    }
}

class LRUCache {
    private HashMap<Integer, Node> cache;
    private Node head;
    private Node tail;
    private int cap;

    public LRUCache(int capacity) {
        cache = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.prev = null;
        head.next = tail;
        tail.prev = head;
        tail.next = null;
        this.cap = capacity;
    }

    /**
     * insert in the beginning
     */
    private void insert(Node newNode) {
        Node headNext = head.next;
        headNext.prev = newNode;
        head.next = newNode;
        newNode.next = headNext;
        newNode.prev = head;
    }

    private void remove(Node deleteNode) {
        if (cache.containsKey(deleteNode.key)) {
            Node node = cache.get(deleteNode.key);
            Node prevNode = node.prev;
            Node nextNode = node.next;
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
        }
    }

    public int get(int key) {
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            remove(node);
            insert(node);
            return node.value;
        }
        return -1;
    }

    public void put(int key, int value) {
        Node newNode = new Node(key, value);
        if (cache.containsKey(key)) {
            remove(newNode);
        }
        cache.put(key, newNode);
        insert(newNode);

        if (cache.size() > cap) {
            Node tailPrev = this.tail.prev;
            remove(tailPrev);
            cache.remove(tailPrev.key);
        }
    }
}