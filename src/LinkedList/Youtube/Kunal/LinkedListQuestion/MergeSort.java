package LinkedList.Youtube.Kunal.LinkedListQuestion;

import LinkedList.LeetCode.ListNode;

public class MergeSort {

    private ListNode head;
    private ListNode tail;

    public void insert(int val){
        ListNode node = new ListNode(val);
        node.next = head;
        head = node;

        if (tail == null) {
            tail = head;
        }
    }
    public void display() {
        ListNode current = head;
        while (current != null){
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.print("END");
        System.out.println();
    }
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode mid = getMid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(mid);
        return merge(left, right);
    }

    public ListNode merge(ListNode l1, ListNode l2){
        if(l1 == null || l2 == null){
            return l1!=null?l1:l2;
        }
        ListNode mergeNode = new ListNode(-1);
        ListNode dummy = mergeNode;
        ListNode h1 = l1;
        ListNode h2 = l2;
        while (h1 !=null && h2 !=null){
            if(h1.val >= h2.val){
                dummy.next = h2;
                h2 = h2.next;
                dummy = dummy.next;
            } else{
                dummy.next = h1;
                h1 = h1.next;
                dummy = dummy.next;
            }
        }
        if(h1!=null){
            dummy.next = h1;
        } else{
            dummy.next = h2;
        }
        return mergeNode.next;
    }
    public ListNode middleNode(ListNode head) {
        ListNode s = head;
        ListNode f = head;

        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }
        return s;
    }
    public ListNode getMid(ListNode head){
        ListNode midPrev = null;
        while (head != null && head.next != null) {
            midPrev = (midPrev == null) ? head : midPrev.next;
            head = head.next.next;
        }
        ListNode mid = midPrev.next;
        midPrev.next = null;
        return mid;
    }

    // reverse LinkedList using recursions
    private void reverse(ListNode node) {
        if (node == tail) {
            head = tail;
            return;
        }
        reverse(node.next);
        tail.next = node;
        tail = node;
        tail.next = null;
    }

    private ListNode reverseInplace(ListNode node) {
        if (node == null) return node; // If the list is empty, return null

        ListNode prev = null;
        ListNode present = node;

        while (present != null) {
            ListNode next = present.next;  // Save the next node before changing present.next
            present.next = prev;           // Reverse the pointer
            prev = present;                // Move prev forward
            present = next;                // Move present to the next node
        }

        return prev; // prev will be the new head of the reversed list
    }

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
    public boolean isPalindrome(ListNode head){
        if(head == null) return true;
        ListNode current = head;
        ListNode mid = middle(head);
        ListNode reverseHead = reverseInplace(mid);
        while (reverseHead != null){
            if(reverseHead.val != current.val) return false;
            reverseHead = reverseHead.next;
            current = current.next;
        }
        return true;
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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;
        ListNode mid = getMid(head);
        ListNode secondHead = reverseInplace(mid);
        ListNode firstHead = head;
        while ( firstHead != null && secondHead!=null){
           ListNode temp = firstHead.next;
           firstHead.next = secondHead;
           firstHead = temp;

            temp = secondHead.next;
            secondHead.next = firstHead;
            secondHead = temp;
        }
    if(firstHead != null){
        firstHead.next =null;
    }
    }
    public ListNode reverseKGroup(ListNode node, int k) {
        if(k <= 1 || node  == null) return node;
        ListNode current = node;
        ListNode prev = null;
        int length = getLength(node);
        int count = length / k;
        while (count>0){
            ListNode last = prev;
            ListNode newNode = current;
            ListNode next = current.next;
            for (int i = 0; current != null && i < k; i++) {
                current.next = prev;
                prev = current;
                current = next;
                if (next != null) {
                    next = next.next;
                }
            }
            if(last != null){
                last.next = prev;
            } else {
                head = prev;
            }
            newNode.next = current;
            prev = newNode;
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

    public ListNode practice(ListNode node){
        int pos =2;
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
        curr = prev.next;
        prev.next = null;
        ListNode walker = curr;
        while (walker.next != null) {
            walker = walker.next;
        }
        walker.next = node;

        return curr;
    }

    public static void main(String[] args) {
//        int marks = 41;
//        String[] result = {"Fail","Pass"};
//        System.out.println(result[marks / 35]);
        MergeSort ll = new MergeSort();
//        ll.insert(8);
//        ll.insert(7);
//        ll.insert(6);
        ll.insert(5);
        ll.insert(4);
        ll.insert(3);
        ll.insert(2);
        ll.insert(1);
        ll.display();
//        ll.reverse(ll.head);
//        ll.reverseInPlace(ll.head);
//        ll.reverseBetween(ll.head,2,5);
//        ll.isPalindrome(ll.head));
//        ll.reorderList(ll.head);
//        ll.reverseKGroup(ll.head,3);
        ll.practice(ll.head);
        ll.display();
    }
    private class ListNode{
        int val;
        ListNode next;
        public ListNode() {
        }
        ListNode(int x) {
            val = x;
            next = null;
        }
    }
}
