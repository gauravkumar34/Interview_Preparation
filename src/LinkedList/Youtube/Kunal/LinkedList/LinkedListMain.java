package LinkedList.Youtube.Kunal.LinkedList;
//    video  -> https://youtu.be/58YbpRDc4yw?si=pkBAUo6mLGrfR6ZH

public class LinkedListMain {
    public static void main(String[] args) {
        CustomLinkedList ll = new CustomLinkedList();
        ll.insertFirst(12);
        ll.insertFirst(13);
        ll.insertFirst(14);
        ll.insertFirst(15);
        ll.insertFirst(16);
        ll.insertLast(99);
        ll.llInsertRecursion(50,4);
//        System.out.print(ll.deleteFirst());
//        ll.insert(100,3);
//        System.out.print(ll.deleteLast());
//        System.out.println(ll.delete(3));
//        ll.find(13);
        ll.display();
//        CustomDLL dll = new CustomDLL();
//        dll.insertFirst(11);
//        dll.insertFirst(19);
//        dll.insertFirst(12);
//        dll.insertLast(20);
//        dll.insertLast(99);
//        dll.insert(25,3);
//        dll.insert(50,6);
//        dll.display();
//        CircularLL circularLL =new CircularLL();
//        circularLL.insert(29);
//        circularLL.insert(11);
//        circularLL.insert(19);
//        circularLL.insert(12);
//        circularLL.insert(20);
//        circularLL.delete(12);
//        circularLL.display();
    }
}
