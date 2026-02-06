package LinkedList.Book.StackLinkedList;

public class main {
    public static void main(String[] args) {
        LinkedListStack linkedListStack = new LinkedListStack();
        linkedListStack.push(20);
        linkedListStack.push(30);
        linkedListStack.push(40);
        linkedListStack.pop();
        linkedListStack.pushQueue(90);
        linkedListStack.displayStackLinkedList();
    }
}
