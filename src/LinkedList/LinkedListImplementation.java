package LinkedList;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class LinkedListImplementation {
    private Node head;
    //add element at the end
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }
    //traverse code
    public void traverse(Node data){
        Node current = data;
        while (current!=null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    // insert in middle
    public void insert(int data, Node head, int pos){
        Node toAddData = new Node(data);
        if(pos ==0 ){
            toAddData.next = head;
            head = toAddData;
            return;
        }
        Node prev  = head;
        for (int i=0; i<pos-1; i++){
            prev = prev.next;
        }
        toAddData.next = prev.next;
        prev.next = toAddData;
    }
    // delete data from linkedList
    public void delete(Node head, int pos){
        if(pos ==0 ){
            head = head.next;
            return;
        }
        Node prev = head;
        for (int i=0; i<pos -1;i++){
            prev = prev.next;
        }
        prev.next=prev.next.next;
    }
    // reverse linked list
    Node reverse(Node head){
        Node current = head;
        Node prev = null;
        while (current != null){
            Node temp = current.next;
            current.next = prev;
            prev = current;
            current = temp;
        }
        return prev;
    }
    //recursively reverse
    Node reverseRecursively(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node newHead = reverseRecursively(head.next);
        Node headNext = head.next;
        headNext.next = head;
        head.next = null;
        return newHead;
    }


}
