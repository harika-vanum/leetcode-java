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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        HashSet<Integer> values = new HashSet<>();
        while(curr != null){
            if(values.contains(curr.val)){
                prev.next = curr.next;
            }
            else{
                values.add(curr.val);
                prev = curr;
            }
            curr = curr.next;
        }

        return head;
    }
}