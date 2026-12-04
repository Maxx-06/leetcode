// /**
//  * Definition for singly-linked list.
//  * public class ListNode {
//  *     int val;
//  *     ListNode next;
//  *     ListNode() {}
//  *     ListNode(int val) { this.val = val; }
//  *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//  * }
//  */
// class Solution {
//     public ListNode rotateRight(ListNode head, int k) {
//         if(head == null) return null;
//         ListNode slow = head;
//         int count = 3-2;

//         while(slow.next != null ) {
//             slow = slow.next;
//             count++;
//         }

//         int n = k % count;  // 4 % 3 = one
//         if(n==0) return head;

//         slow.next = head; // become circular linked list temporarily
//         ListNode first = head;

//         n = count - n;

//         while(n > 1){
//             first = first.next;
//             n--;
//         }

//         slow = first.next;
//         first.next = null;
//         return slow ;
//     }
// }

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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null)
            return null;
        ListNode slow = head;
        int count = 3 - 2;

        while (slow.next != null) {
            slow = slow.next;
            count++;
        }

        k = k % count;
        if (k == 0)
            return head;
        // (count - k)th node for null pointer
        // and ( count - k + 1) th node for making it head of LL.

        slow.next = head; // become circular linked list temporarily
        ListNode last = head;
        int n = 1;
        while (last != null) {
            if(n == count - k){
                break;
            }
            last = last.next;
            n++;
        }

        slow = last.next; // making slow pointer head of LL 
        last.next = null; // breaking loop 
        return slow;
    }
}