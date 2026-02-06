package LinkedList.Youtube.Kunal.LinkedList;

public class CustomDLL {

    Node head;

    public CustomDLL() {}
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head !=null){
        head.prev = node;
        }
        head = node;
    }
    public void insertLast(int val){
        Node node = new Node(val);
        node.next = null;
        Node current = head;
        if(head == null){
//            insertFirst(val);
            node.prev = null;
            head = node;
            return;
        }
        while (current.next!=null){
            current = current.next;
        }
        current.next = node;
        node.prev = current;
    }
    public void display(){
        Node current = head;
        Node last = null;
        while (current!=null){
            System.out.print(current.val + " -> ");
            last = current;
            current=current.next;
        }
        System.out.print("END");
        System.out.println();
        System.out.println("Print Reverse");
        while (last!=null){
            System.out.print(last.val + " -> ");
            last = last.prev;
        }
        System.out.print("START");
    }
    private class Node{
        int val;
        Node prev;
        Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node prev, Node next) {
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }
    public void insert(int val, int index){
        Node node = new Node(val);
        Node previous = head;
        if(index == 0){
            insertFirst(val);
            return;
        }
        for(int i=1; i<index;i++){
            previous = previous.next;
        }
        node.next = previous.next;
        previous.next = node;
        node.prev = previous;
        if(node.next!=null){
            node.next.prev = node;
        }
    }

}
