import java.util.HashMap;
import java.util.Map;

class LRUCache {
    class Node {
        int key, val;
        Node prv, nxt;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    private Map<Integer, Node> map = new HashMap<>();
    private int cap;
    private Node head, tail;

    public LRUCache(int cap) {
        this.cap = cap;
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.nxt = tail;
        tail.prv = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        rem(node);
        add(node);
        return node.val;
    }

    public void put(int key, int val) {
        if (map.containsKey(key)) rem(map.get(key));
        if (map.size() == cap) rem(tail.prv);
        add(new Node(key, val));
    }

    private void add(Node node) {
        map.put(node.key, node);
        node.nxt = head.nxt;
        node.nxt.prv = node;
        node.prv = head;
        head.nxt = node;
    }

    private void rem(Node node) {
        map.remove(node.key);
        node.prv.nxt = node.nxt;
        node.nxt.prv = node.prv;
    }
}