package LinkedList.Youtube.Kunal.LinkedList;

class Node{
    int val;
    Node next;
    public Node(int val){
        this.val = val;
        this.next = null;
    }
}
class SingleLinkedList{
    Node head;
    public SingleLinkedList(){
        head = null;
    }
    public void insert(int val){
        if(head == null){
            head = new Node(val);
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = new Node(val);
    }

    public void display(){
        if(head == null)
            return;
        Node node = head;
        while(node != null){
            System.out.print(node.val+  " -> ");
            node = node.next;
        }
        System.out.println("null");
    }
}
class Main {
    public static void main(String[] args) {
        // System.out.println("Try programiz.pro");
        SingleLinkedList s1 = new SingleLinkedList();
        s1.insert(1);
        s1.insert(2);
        s1.insert(3);
        s1.insert(4);
        s1.insert(5);
        // s1.head = reverseLinkedList(s1.head);
        s1.head = reverseKgroup(s1.head,2);
        s1.display();
    }
    private static Node reverseLinkedList(Node head){
        Node prev = null;
        Node curr = head;
        while(curr != null){
            Node temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
    /* IMPORTANT */
    private static Node reverseKgroup(Node head, int k){
        Node node = head;
        for(int i=0;i<k;i++){
            if(node  == null)
                return head;
            node = node.next;
        }
        Node prev = null;
        Node curr = head;
        for(int i=0;i<k;i++){
            Node temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        head.next = reverseKgroup(curr, k);
        return prev;
    }
}

