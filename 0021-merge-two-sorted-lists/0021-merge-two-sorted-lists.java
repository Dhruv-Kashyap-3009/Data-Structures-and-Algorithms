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
    private void merge(ListNode tail, ListNode list1, ListNode list2){
        if(list1==null && list2==null) return;
        if(list1==null){
            tail.next = list2;
            return;
        }
        if(list2==null){
            tail.next = list1;
            return;
        }

        if(list1.val <= list2.val){
            ListNode temp = list1;
            list1 = list1.next;

            tail.next = temp;
            tail = tail.next;
        }else{
            ListNode temp = list2;
            list2 = list2.next;

            tail.next = temp;
            tail = tail.next;
        }

        merge(tail, list1, list2);
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode newHead = new ListNode(-1);
        ListNode tail = newHead;

        merge(tail, list1, list2);

        return newHead.next;
    }
}