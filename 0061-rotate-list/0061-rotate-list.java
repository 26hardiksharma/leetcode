class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;

        int length = 0;
        ListNode curr = head;

        while (curr != null) {
            length++;
            curr = curr.next;
        }

        k %= length;
        if (k == 0) return head;

        ListNode fast = head;
        ListNode prev = head;

        for (int i = 0; i < length - k; i++) {
            prev = fast;
            fast = fast.next;
        }

        ListNode copy = fast;
        prev.next = null;

        ListNode dummy = copy;
        while (dummy.next != null) {
            dummy = dummy.next;
        }

        dummy.next = head;

        return copy;
    }
}