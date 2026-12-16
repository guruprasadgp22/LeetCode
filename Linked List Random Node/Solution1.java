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
    List<Integer> arr;
    public Solution(ListNode head) {
        arr = new ArrayList<>();
        while(head != null) {
            arr.add(head.val);
            head = head.next;
        }
    }
    
    public int getRandom() {
        Random random = new Random();
        int n = arr.size();
        int num = 1 + random.nextInt(100000);
        return arr.get(num % n);
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(head);
 * int param_1 = obj.getRandom();
 */
