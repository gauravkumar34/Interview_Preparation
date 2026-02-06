package LinkedList.Book.StackLinkedList;

public class LinkStack {
    long dData;
    LinkStack next;
    public LinkStack(long dData){
        this.dData = dData;
        this.next = null;
    }
    public void displayLinkStack(){
        System.out.println(dData+ " ");
    }
}
