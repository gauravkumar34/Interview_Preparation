package LinkedList;

public class ReverseNodesinkGroup {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }
    public static ListNode buildList(int[] arr) {
        if (arr.length == 0) return null;

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }

        return head;
    }
    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3
        ListNode head = buildList(new int[]{1,2,3,4,5,6});

        int k = 2;

        ReverseNodesinkGroup obj = new ReverseNodesinkGroup();
        ListNode result = obj.reverseKGroup(head, k);

        printList(result);
    }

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

    public int getLength(ListNode node) {
        int size = 0;
        ListNode curr = node;
        while (curr != null) {
            curr = curr.next;
            size++;
        }
        return size;
    }

    public static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
}