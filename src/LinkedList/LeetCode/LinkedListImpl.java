package LinkedList.LeetCode;

import LinkedList.Book.Link;
import LinkedList.LeetCode.Node;
import LinkedList.Youtube.Kunal.LinkedListQuestion.MergeSort;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class LinkedListImpl implements LinkedListIn {
    @Override
    public Boolean palindromeLinkedList(Node head) {
    if(head == null)
        return true;
    Node mid = middle(head);
    Node last = reverse(mid.next);
    Node current = head;
    while (last != null){
        if(last.data != current.data){
            return false;
        }
        last = last.next;
        current = current.next;
    }
    return true;
    }
    Node middle(Node head){
        Node slow = head;
        Node fast = head;
        while (fast !=null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    Node reverse(Node head){
        Node current = head;
        Node prev = null;
        while (current != null){
            Node temp = current.next;
            current.next = prev;
            prev = current;
            current = temp;
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head){
        System.out.println(middle(head));
        return false;
    }
    ListNode middle(ListNode node){
        if(node == null) return node;
        ListNode slow = node;
        ListNode fast = node;
        while (fast !=null && fast.next !=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }
    @Override
    public Node getIntersectionNode(Node headA, Node headB) {
        if(headB == null || headA == null) return null;
        Node apointer = headA;
        Node bpointer = headB;
        while (apointer != bpointer){
            if(apointer == null){
                apointer = headB;
            } else{
                apointer = apointer.next;
            }
            if(bpointer == null){
                bpointer = headA;
            } else{
                bpointer = bpointer.next;
            }
        }
        return apointer;
    }

    @Override
    public Node removeNthFromEnd(Node head, int pos) {
        if(pos == 0){
            head = head.next;
            return head.next;
        }
        Node prev = head;
        for(int i=0; i<pos-1; i++){
            while (head.next!= null){
                prev = prev.next;
            }
            prev.next = prev.next.next;
        }
        return prev;
    }
    @Override
    public boolean compareLists(Node head1, Node head2) {
        if (head1 == null || head2 == null) return false;
        while (head1 != null && head2 != null) {
            if (head1.data != head2.data) {
                return false;
            }
            head1 = head1.next;
            head2 = head2.next;
        }
        return true;
    }
    @Override
    public int getNode(Node llist, int positionFromTail){
        if (positionFromTail == 0) return llist.data;
        for (int i = 0; i < positionFromTail - 1; i++) {
            if (llist != null) {
                llist = llist.next;
            }
        }
        return llist.data;
    }
    @Override
    public Node deleteDuplicates(Node head) {
        Node dummy = new Node(0);
        dummy.next = head;
        Node current = head;
        Node previous =dummy;
        while(current!=null){
            if ( current.next !=null && current.data == current.next.data) {
                while (current.next != null && current.data == current.next.data){
                    current = current.next;
                }
                previous.next = current.next;
            } else{
                previous = previous.next;
            }
            current = current.next;
        }
        return dummy.next;
    }
    @Override
    public Node swapPairs(Node head) {
        if(head!= null  && head.next != null) return null;
        Node dummy =  new Node(0);
        dummy.next = head;
        Node prev = dummy;
        while ( head!=null && head.next != null){
            Node first = head;
            Node second = head.next;
            //swap
            prev.next = second;
            first.next = second.next;
            second.next = first;

            //move
            prev = first;
            head = first.next;
        }
        return dummy.next;
    }
    @Override
    public boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    @Override
    public Node addTwoNumbers(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node current = dummy;
        int carry = 0;
        while(l1!= null && l2!=null){
            int x = (l1 !=null) ? l1.data :0;
            int y = (l2 !=null) ? l2.data :0;
            int sum = x + y + carry;
            carry = sum/10;
            int rem = sum%10;
            current.next = new Node(rem);
            current = current.next;
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        if (carry > 0) {
            current.next = new Node(carry);
        }
        return dummy.next;
    }

    @Override
    public Node mergeTwoLists(Node list1, Node list2) {
        if(list1 == null || list2 == null){
            return list1!=null?list1:list2;
        }
        Node mergedSort = new Node(0);
        while(list1!=null && list2!=null){
            if(list1.data > list2.data){
                mergedSort.next = list1;
                list1 = list1.next;
            } else{
                mergedSort.next = list2;
                list2 = list2.next;
            }
        }
        if(list1!=null){
            mergedSort.next = list1;
        } else {
            mergedSort.next = list2;
        }
        return mergedSort.next;
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null || list2 == null){
            return list1!=null?list1:list2;
        }
       ListNode f = list1;
       ListNode s = list2;
       ListNode mergeNode = new ListNode(-1);
       ListNode dummy = mergeNode;
       while (f!= null && s!=null){
           if(f.val < s.val){
               dummy.next = f;
               f = f.next;
           }else{
               dummy.next = s;
               s = s.next;
           }
           dummy = dummy.next;
       }
       if(f==null){
           dummy.next = s;
//           s = s.next;
       }else{
           dummy.next = f;
//           f = f.next;
       }
       return mergeNode.next;
    }

    @Override
    public Node detectCycle(Node head) {
//        Brute force -> HashSet
        Node slow = head;
        Node fast = head;
        while (fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                while (head != slow){
                    head = head.next;
                    slow = slow.next;
                }
                return slow;
            }
        }
        return null;
    }

    @Override
    public ListNode deleteDuplicates83(ListNode head) {
//        ListNode dummy = new ListNode(0);
//        if(head == null) return head;
//        ListNode current = head;
//        ListNode prev = dummy;
//        prev.next = head;
//        while (current!=null && current.next !=null){
//            if(current.next !=null  && current.val == current.next.val){
//                while (current.next !=null && current.val == current.next.val){
//                    current = current.next;
//                }
//                prev.next = current;
//                prev = prev.next;
////                current = current.next;
//            } else{
//                prev = prev.next;
//            }
//            current = current.next;
//        }
//        return dummy.next;
            ListNode node = head;
            if(head == null) return head;
            while (head.next !=null){
                if(head.val == head.next.val){
                    head.next = head.next.next;
                } else{
                    head = head.next;
                }
            }
            return node;
    }

    @Override
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next !=null){
            if(prev.next.val == val){
                prev.next = prev.next.next;
            }else{
                prev = prev.next;
            }
        }
        return dummy.next;
    }

    @Override
    public ListNode removeNthFromEnd(ListNode head, int pos) {
        int size = 0;
        ListNode current = head;
        ListNode prev = head;
        while (prev!=null){
            prev =prev.next;
            size++;
        }
        if (pos == size) {
            return head.next;
        }
        for (int i=1; i<(size-pos);i++){
            current =current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }

    @Override
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;
        do{
            slow = sumSquare(n);
            fast = sumSquare(sumSquare(fast));
        }while (slow!=fast);
        if(slow==1) return true;
        return false;
    }

    @Override
    public ListNode reverseList(ListNode node) {
        if(node == null) return node;
        ListNode prev = null;
        ListNode present = node;
        ListNode next = present.next;
        while (present != null){
            present.next = prev;
            prev = present;
            present = next;
            if(next != null){
                next = next.next;
            }
        }
//        head = prev;
        return prev;
    }

    @Override
    public ListNode reverseBetween(ListNode node, int left, int right) {
        if(right == left ) return node;
        ListNode prev = null;
        ListNode current = node;
        for(int i=0; current!= null && i< left-1;i++){
            prev = current;
            current = current.next;
        }
        ListNode last = prev;
        ListNode newNode = current;
        ListNode next = current.next;

        for(int i=0; current!= null && i<(right - left +1);i++){
            current.next = prev;
            prev = current;
            current = next;
            //  next = next.next;
            if(next != null){
                next = next.next;
            }
        }
        if(last != null){
            last.next = prev;
        } else {
            node = prev;
        }
        newNode.next = current;

        return node;

    }
    public int sumSquare(int n){
        int digit =0;
        while (n>0){
        int rem = n%10;
        digit += rem*rem;
        n =n/10;
        }
        return digit;
    }
    @Override
    public void reorderList(ListNode head) {
        ListNode current = head;
        ListNode mid = middle(head);
        ListNode secondHead = reverseList(mid);
        ListNode dummy = new ListNode(0);
        while (secondHead!=null){
            dummy.next = current;
            current = secondHead;
            current = current.next;
            secondHead =secondHead.next;
        }
        head = dummy.next;
//        return dummy.next;
    }

    @Override
    public ListNode reverseKGroup(ListNode head, int k) {
        if (k <= 1 || head == null) {
            return head;
        }

        ListNode current = head;
        ListNode prev = null;

        int length = getLength(head);
        int count = length / k;
        while (count > 0) {
            ListNode last = prev;
            ListNode newEnd = current;

            ListNode next = current.next;
            for (int i = 0; current != null && i < k; i++) {
                current.next = prev;
                prev = current;
                current = next;
                if (next != null) {
                    next = next.next;
                }
            }

            if (last != null) {
                last.next = prev;
            } else {
                head = prev;
            }

            newEnd.next = current;

            prev = newEnd;
            count--;
        }
        return head;
    }
    public int getLength(ListNode node){
        int size=0;
        ListNode curr = node;
        while (curr != null){
            curr = curr.next;
            size++;
        }
        return size;
    }
    @Override
    public ListNode oddEvenList(ListNode head) {
        int i=0;
        ListNode even = new ListNode(-1);
        ListNode odd = new ListNode(-1);
        ListNode oddHead = odd;           // To keep track of the start of the odd list
        ListNode evenHead = even;
        ListNode current = head;

        while (current != null) {
            if (i % 2 != 0) {
                even.next = current;
                even = even.next;
            } else {
                odd.next = current;
                odd = odd.next;
            }
            current = current.next;
            i++;
        }
        even.next = null;  // End the even list
        odd.next = evenHead.next;   // Connect the odd list to the even list
//        return odd.next;
        return oddHead.next;
    }

    @Override
    public ListNode rotateRight(ListNode node, int pos) {
        int len  = getLength(node);
        ListNode curr = node;
        ListNode last = node;
        if (node == null || node.next == null || pos == 0) return node;
        pos = pos % len;
        if (pos == 0) return node;
        ListNode prev = node;
        for (int i = 1; i < len - pos; i++) {
            prev = prev.next;
        }
//        curr = prev.next;
        curr = prev.next;
        prev.next = null;
//        curr.next = null;
        ListNode walker = curr;
        while (walker.next != null) {
            walker = walker.next;
        }
        walker.next = node;

        return curr;
    }

    @Override
    public ListNode mergeKLists(ListNode[] lists) {
        return null;
    }

    @Override
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n = getLength(head);

        return new ListNode[0];
    }

    List<Integer> linkedListToArray (ListNode head) {
        // add your logic here
        List<Integer> ans = new ArrayList<>();
        ListNode current = head;
        while (current!=null){
            ans.add(current.val);
            current =current.next;
        }
        return ans;
    }
}
