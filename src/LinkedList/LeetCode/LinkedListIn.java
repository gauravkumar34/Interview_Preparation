package LinkedList.LeetCode;

import LinkedList.LeetCode.Node;

public interface LinkedListIn {
    /*
     * These are important topics that are asked from LinkedList
     * Reverse,
     * Recursion Reverse,
     * Reverse between,
     * Reverse K Groups
     * Reverse K Alternative
     */


//    {
//     reverse, fast & slow is imp for linked list
//    }
//   Fb apple ms netflix https://leetcode.com/problems/palindrome-linked-list/description/
    Boolean palindromeLinkedList(Node head);
//    https://leetcode.com/problems/intersection-of-two-linked-lists/
    Node getIntersectionNode(Node headA, Node headB);
//    https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/
    Node removeNthFromEnd(Node head, int pos);
//    https://www.hackerrank.com/challenges/compare-two-linked-lists/problem
    boolean compareLists(Node head1, Node head2);
    int getNode(Node llist, int positionFromTail);
//    https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
    Node deleteDuplicates(Node head);
//  vv -imp   https://leetcode.com/problems/swap-nodes-in-pairs/
    Node swapPairs(Node head);
//   LC-141 https://leetcode.com/problems/linked-list-cycle/?envType=study-plan-v2&envId=top-interview-150
    boolean hasCycle(Node head);
//  imp   https://leetcode.com/problems/add-two-numbers/?envType=study-plan-v2&envId=top-interview-150
    Node addTwoNumbers(Node l1, Node l2);
// imp    https://leetcode.com/problems/merge-two-sorted-lists/?envType=study-plan-v2&envId=top-interview-150
    Node mergeTwoLists(Node list1, Node list2);
// Amazon,MS LC-142  https://leetcode.com/problems/linked-list-cycle-ii/description/
    Node detectCycle(Node head);
//    https://leetcode.com/problems/remove-duplicates-from-sorted-list/?envType=problem-list-v2&envId=linked-list
    ListNode deleteDuplicates83(ListNode head);
//    https://leetcode.com/problems/remove-linked-list-elements/?envType=problem-list-v2&envId=linked-list
    ListNode removeElements(ListNode head, int val);
//   imp https://leetcode.com/problems/remove-nth-node-from-end-of-list/
    ListNode removeNthFromEnd(ListNode head, int pos);
// Google LC-202    https://leetcode.com/problems/happy-number/description/
    boolean isHappy(int n);
// Google, Apple, MS, Amazon LC-206  https://leetcode.com/problems/reverse-linked-list/
    ListNode reverseList(ListNode head);
//  Google, Apple, MS, Amazon LC-92  https://leetcode.com/problems/reverse-linked-list-ii/
    ListNode reverseBetween(ListNode head, int left, int right);
//  25. Reverse Nodes in k-Group  https://leetcode.com/problems/reverse-nodes-in-k-group/description/?envType=problem-list-v2&envId=linked-list
    ListNode reverseKGroup(ListNode head, int k);
    //   Google, Apple, FB LC-143  https://leetcode.com/problems/reorder-list/description/?envType=problem-list-v2&envId=linked-list
    void reorderList(ListNode head);
//    LC-328  https://leetcode.com/problems/odd-even-linked-list/description/?envType=problem-list-v2&envId=linked-list
    ListNode oddEvenList(ListNode head);
//    https://leetcode.com/problems/rotate-list/?envType=problem-list-v2&envId=linked-list
    ListNode rotateRight(ListNode node, int pos);
//    https://leetcode.com/problems/merge-k-sorted-lists/?envType=problem-list-v2&envId=linked-list
    ListNode mergeKLists(ListNode[] lists);
//    https://leetcode.com/problems/split-linked-list-in-parts/
    public ListNode[] splitListToParts(ListNode head, int k);


}
