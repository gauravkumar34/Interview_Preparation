package LinkedList.Book.StackLinkedList;

import LinkedList.Book.Link;

public class LinkStackList{
    private LinkStack head;

    public LinkStackList(){
        head = null;
    }
    public boolean isEmpty(){
        return (head == null);
    }
    public void insertFirst(long id){
        LinkStack newNode = new LinkStack(id);
        newNode.next = head;
        head = newNode;
    }
    //Queue
    public void insertLast(long id){
        LinkStack newNode = new LinkStack(id);
        if(isEmpty()){
            newNode.next = head;
            head = newNode;
        }
        LinkStack current = head;
        while (current.next!=null){
            current = current.next;
        }
        current.next = newNode;
    }
    public long deleteFirst(){
        LinkStack temp = head;
        head = head.next;
        return temp.dData;
    }

    public void displayList(){
        LinkStack current = head;
        while (current != null){
            current.displayLinkStack();
            current = current.next;  // This is the correct way to traverse the list
        }
    }
}
