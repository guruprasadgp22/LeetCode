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
        Stack<ListNode> stack = new Stack<>();
        ListNode curr = head;

        while(curr != null) {
            stack.add(curr);
            curr = curr.next;
        }
        int k = stack.size()/2;
        curr = head;
        while(k > 0) {
            ListNode topNode = stack.pop();
            ListNode temp = curr.next;
            curr.next = topNode;
            topNode.next = temp;
            curr = temp;
            k--;
        }
        curr.next = null;
    }
}
