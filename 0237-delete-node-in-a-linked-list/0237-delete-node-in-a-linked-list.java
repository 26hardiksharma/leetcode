/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        ListNode next = node.next;
        ListNode curr = node;
        ListNode prev = null;
        while(next != null) {
            curr.val = next.val;
            next = next.next;
            if(prev == null) {
                prev = curr;
            } else {
                prev = prev.next;
            }
            curr = curr.next;
        }
        prev.next = null;
    }
}