/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        // Step 1: Split the list into two halves
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode first = head;
        ListNode second = slow.next;
        slow.next = null;

        // Step 2: Reverse the second half
        ListNode prev = null, curr = second;
        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        second = prev;

        // Step 3: Merge two halves
        ListNode temp1, temp2;
        while (second != null) {
            temp1 = first.next;
            temp2 = second.next;
            first.next = second;
            second.next = temp1;
            first = temp1;
            second = temp2;
        }
        // ListNode dummy = new ListNode(0);
        // ListNode node = dummy;

        // while (first != null && second != null) {
        //     node.next = first;
        //     first = first.next;
        //     node = node.next;

        //     node.next = second;
        //     second = second.next;
        //     node = node.next;
        // }

        // // If there are remaining nodes in the first half, append them
        // if (first != null) {
        //     node.next = first;
        // }

        // head = dummy.next; // Update the head of the reordered list
    }

}
