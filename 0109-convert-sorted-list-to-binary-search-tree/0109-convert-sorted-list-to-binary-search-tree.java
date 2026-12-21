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
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode build(List<Integer> l,int si,int ei) {
        if(si>ei) return null;

        int mid = si + (ei-si)/2;

        TreeNode r = new TreeNode(l.get(mid));
        r.left = build(l,si,mid-1);
        r.right = build(l,mid+1,ei);
        return r;
    }
    public TreeNode sortedListToBST(ListNode head) {
        List<Integer> l = new ArrayList<>();

        ListNode curr =head;
        while(curr != null) {
            l.add(curr.val);
            curr = curr.next;
        }

        return build(l,0,l.size()-1);
    }
}