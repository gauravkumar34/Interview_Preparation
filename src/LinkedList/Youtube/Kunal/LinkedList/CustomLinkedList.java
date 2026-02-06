package LinkedList.Youtube.Kunal.LinkedList;

import LinkedList.LeetCode.ListNode;

public class CustomLinkedList {
    private Node head;
    private Node tail;
    private int size;
    public CustomLinkedList(){}
    public CustomLinkedList(int size){
        this.size = 0;
    }
    public void insertFirst(int val){
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
        if(tail == null){
            tail = head;
        }
        size++;
    }
    public void insertLast(int val){
        Node node = new Node(val);
        if(tail == null){
            insertFirst(val);
            return;
        }
        tail.next = node;
        tail = node;
        size++;
    }
    public void insert(int val, int index){
        if(index == 0){
            insertFirst(val);
            return;
        }
        if(index == size){
            insertLast(val);
            return;
        }
        Node temp = head;
        for (int i=1; i<index; i++ ){
            temp = temp.next;
        }
        Node node = new Node(val,temp.next);
        temp.next =node;
        size++;
    }
    public int deleteFirst(){
        int temp = head.val;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return temp;
    }
    public Node get(int index){
        Node node = head;
        for (int i=0; i<index;i++){
            node = node.next;
        }
        return node;
    }
    public int deleteLast(){
        if(size < 1){
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        int val = tail.val;
        tail = secondLast;
        tail.next=null;
        return val;
    }
    public int delete(int index){
        if(index == 0){
            return deleteFirst();
        }
        if(index == size-1){
            return deleteLast();
        }
        Node prev = get(index-1);
        int val = prev.next.val;
        prev.next = prev.next.next;
        return val;
    }
    public Node find(int val){
        Node node = head;
        while (node != null){
            if(node.val == val){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public void display(){
        Node current = head;
        while (current != null){
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.print("END");
    }
    // 1. void return type and make changes in ll.
    // 2. node return type that return the list node to change the structure.
    public void llInsertRecursion(int val, int index){
        head = insertRec(val,index,head);
    }
    private Node insertRec(int val, int index, Node node){
        if(index == 0){
            Node temp = new Node(val,node);
            size++;
            return temp;
        }
       node.next = insertRec(val, index-1,node.next);
        return node;

    }
    private class Node{
        private int val;
        private Node next;
        public Node(int val){
            this.val = val;
        }
        public Node(int val, Node next){
            this.val = val;
            this.next = next;
        }
    }

}
