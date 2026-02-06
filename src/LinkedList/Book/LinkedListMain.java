package LinkedList.Book;
import LinkedList.Book.LinkedList;
public class LinkedListMain {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
//        linkedList.insertFirst(22, 2.99);
        linkedList.insertInSorted(10, 100.99);
        linkedList.insertInSorted(20, 100.99);
        linkedList.insertInSorted(30, 100.99);
        linkedList.insertInSorted(40, 100.99);
        linkedList.insertInSorted(35, 100.99);
        linkedList.displayFirst();
//        linkedList.displayFirst();
//        linkedList.insertFirst(44, 4.99);
//        linkedList.insertFirst(66, 6.99);
//        linkedList.insertFirst(88, 8.99);
//        linkedList.insertLast(100, 100.99);
//        while (!linkedList.isEmpty()){
//            Link aLink = linkedList.deleteFirst();
//            aLink.display();
//        }
//        Link f = linkedList.find(60);
//        if(f != null){
//            System.out.println(f.dData);
//        }
//        Link d = linkedList.delete(44);
//        if(d != null){
//            System.out.println(d.dData);
//        }
    }
}
