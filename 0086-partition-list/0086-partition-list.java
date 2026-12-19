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
    public ListNode partition(ListNode head, int x) {
        ListNode dummy1 = new ListNode(0);
        ListNode dummy2 = new ListNode(0);

        ListNode D1 = dummy1;
        ListNode D2 = dummy2;

        ListNode curr = head;

        while(curr != null){
            if(curr.val < x){
                D1.next = curr;
                D1 = D1.next;
            }
            else{
                D2.next = curr;
                D2 = D2.next;
            }
            curr = curr.next;
        }

        D1.next = dummy2.next;
        dummy2.next = null;
        head = dummy1.next;
        dummy1.next = null; 
        D2.next = null;

        return head;
    }
}