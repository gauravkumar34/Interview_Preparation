package LinkedList;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    class Node{
        int key;
        int val;
        Node prev;
        Node next;

        Node(int k, int v){
            this.key = k;
            this.val = v;
        }
    }

    Node head = new Node(-1,-1);
    Node tail = new Node(-1,-1);

    int limit;
    Map<Integer, Node> mp;

    public LRUCache(int capacity){
        limit = capacity;
        mp = new HashMap<>();
        head.next = tail;
        tail.prev = head;
    }

    public void put(int key, int val){
        if(mp.containsKey(key)){
            Node oldNode = mp.get(key);
            deleteNode(oldNode);
            mp.remove(key);
        }

        if(mp.size() == limit){
            mp.remove(tail.prev.key);
            deleteNode(tail.prev);
        }

        Node newNode = new Node(key, val);
        addNode(newNode);
        mp.put(key,newNode);
    }

    public int get(int key){
        Node node = mp.get(key);
        if(node == null) return -1;

        deleteNode(node);
        addNode(node);

        return node.val;
    }

    private void addNode(Node newNode){
        Node oldNode = head.next;

        head.next = newNode;
        oldNode.prev = newNode;

        newNode.next = oldNode;
        newNode.prev = head;
    }

    private void deleteNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2); // capacity = 2

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1)); // returns 10

        cache.put(3, 30); // evicts key 2

        System.out.println(cache.get(2)); // returns -1 (not found)

        cache.put(4, 40); // evicts key 1

        System.out.println(cache.get(1)); // returns -1 (not found)
        System.out.println(cache.get(3)); // returns 30
        System.out.println(cache.get(4)); // returns 40
    }
}
