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
    private ListNode reverse(ListNode head){
        if(head==null || head.next==null) return head;

        ListNode newHead = reverse(head.next);
        head.next.next = head;
        head.next = null;

        return newHead;
    }
    public void reorderList(ListNode head) {
        if(head==null || head.next==null) return;

        ListNode slow = head;
        ListNode fast = head.next.next;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode head2 = slow.next;
        slow.next = null;

        head2 = reverse(head2);

        ListNode curr1 = head;
        ListNode curr2 = head2;

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while(curr1!=null && curr2!=null){
            ListNode temp1 = curr1;
            ListNode temp2 = curr2;

            curr1 = curr1!=null?curr1.next:curr1;
            curr2 = curr2!=null?curr2.next:curr2;

            if(temp1!=null){
                tail.next = temp1;
                tail = temp1;
            }
            if(temp2!=null){
                tail.next = temp2;
                tail = temp2;
            }
        }

        head = dummy.next;
    }
}