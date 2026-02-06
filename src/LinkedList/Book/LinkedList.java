package LinkedList.Book;

import LinkedList.Book.StackLinkedList.LinkStack;

public class LinkedList {
    private Link first;
    LinkedList(){
        this.first = null;
    }
    boolean isEmpty(){
        if(first == null) return true;
        return false;
    }
    void insertFirst(int iData, double dData){
        Link newNode = new Link(iData, dData);
            newNode.next = first;
            first = newNode;
    }
    void insertLast(int iData, double dData){
        Link newNode = new Link(iData,dData);
        if (first == null) {
            first = newNode;
            return;
        }
        Link current = first;
        while (current.next!=null){
            current = current.next;
        }
        current.next = newNode;
    }
    Link deleteFirst(){
        Link temp = first;
        first = first.next;
        return temp;
    }
    void displayFirst(){
        Link current = first;
        while (current != null){
            current.display();
            current = current.next;
        }
        System.out.println("");
    }
    Link find(int key) {
        Link current = first;
        while (current.iData != key) {
            if (current.next != null) {
                current = current.next;
            } else {
                return null;
            }
        }
        return current;
    }
    public void insertInSorted(int iData,double dData){

        Link newNode = new Link(iData,dData);
        Link previous =null;
        Link current = first;
        if (current == null || current.iData >= iData) {
            newNode.next = first;
            first = newNode;
            return;
        }
//        System.out.println(current);
        while(current!=null && current.iData < iData){
            previous = current;
            current = current.next;
        }
        previous.next = newNode;
        newNode.next = current;
    }

    public Link delete(int key){
        Link current = first;
        Link previous = first;
        while (current.iData != key){
            if(current.next !=null){
                previous = current;
                current = current.next;
            }else{
                return null;
            }
        }
        if(current == first){
            first = first.next;
        }else{
            previous.next = current.next;
        }
        return current;
    }

}
