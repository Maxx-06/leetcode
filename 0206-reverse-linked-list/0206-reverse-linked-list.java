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
    public ListNode reverseList(ListNode head) {
        ListNode current = head;
        ListNode prev = null;

        while(current != null){

            ListNode nodeAfterCurrent = current.next; // storing node after current coz link will be broken to avoid loosing rest of linked list

            current.next = prev; // connecting current node to prev node 
            prev = current; // move prev node to current node  
            current = nodeAfterCurrent; // finally move current node to next node 

        }
        head = prev;

        return head;
    }
}