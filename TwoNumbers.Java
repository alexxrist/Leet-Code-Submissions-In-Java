/* You are given two non-empty linked lists representing two non-negative integers.
The digits are stored in reverse order, and each of their nodes contains a single digit.
Add the two numbers and return the sum as a linked list.
*/


// Definition for singly-linked list.
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) {this.val = val;}
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
};

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode tmp1 = l1;
        ListNode tmp2 = l2;

        ListNode temp = new ListNode(0);
        ListNode result = temp;
        int carriage = 0;
        while(tmp1 != null || tmp2 != null) {
            int val1 = (tmp1 != null) ? tmp1.val : 0;
            int val2 = (tmp2 != null) ? tmp2.val : 0;

            int value = (val1 + val2 + carriage) % 10;
            carriage = (val1 + val2 + carriage) / 10;
            temp.next = new ListNode(value);

            temp = temp.next;
            tmp1 = (tmp1 != null) ? tmp1.next : null;
            tmp2 = (tmp2 != null) ? tmp2.next : null;
        }
        if(carriage == 1) {
            temp.next = new ListNode(1);
        }

        return result.next;
    }
}

