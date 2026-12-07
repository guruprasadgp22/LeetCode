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
    ListNode curr;
    public void reorderList(ListNode head) {
        curr = head;
        solve(head);
    }

    private void solve(ListNode head) {
        if(head == null) {
            return;
        }
        solve(head.next);
        ListNode temp = curr.next;
        if(curr.next == null) {
            return;
        }
        curr.next = head;
        if(head == curr) {
            curr.next = null;
            return;
        }
        head.next = (head == temp)? null: temp;
        curr = temp;
    }
}
