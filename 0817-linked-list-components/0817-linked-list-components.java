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
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i: nums) set.add(i);

        ListNode curr = head;
        ListNode prev = null;
        while(!set.contains(curr.val)) {
            curr=curr.next;
        }
        
        if(curr == null) return 0;
        int count = 0;
        while(curr != null) {
            if(!set.contains(curr.val)&& set.contains(prev.val)) count++;
            prev = curr;
            curr= curr.next;
        }  

        if(!set.contains(prev.val)) return count;

        return count+1; 
    }
}