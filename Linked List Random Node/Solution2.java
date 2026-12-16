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
    ListNode root;
    Random random = new Random();
    public Solution(ListNode head) {
        root = head;
    }
    
    public int getRandom() {
        int count = 1;
        ListNode curr = root;
        int res = 0;

        while(curr != null) {
            if(random.nextInt(count) == 0) {
                res = curr.val;
            }
            count++;
            curr = curr.next;
        }

        return res;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(head);
 * int param_1 = obj.getRandom();
 */
