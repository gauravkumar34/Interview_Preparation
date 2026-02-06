package LinkedList.Book.StackLinkedList;

public class LinkedListStack {
    private LinkStackList linkStackList;

    public LinkedListStack(){
        linkStackList = new LinkStackList();
    }
    public void push(long id){
     linkStackList.insertFirst(id);
    }
    public void pop(){
        linkStackList.deleteFirst();
    }
    public void pushQueue(long id){
        linkStackList.insertLast(id);
    }
    void displayStackLinkedList(){
        System.out.println("Stack using LinkedList!");
        linkStackList.displayList();
    }
}
